package com.example.update

import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.Settings
import androidx.core.content.FileProvider
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

/**
 * Una versión publicada del APK, tal y como la describe `update.json`.
 *
 * Formato esperado (un JSON estático en el repo o en cualquier URL):
 * {
 *   "versionCode": 3,
 *   "versionName": "1.2",
 *   "apkUrl": "https://github.com/<usuario>/<repo>/releases/download/v1.2/app-debug.apk",
 *   "changelog": ["Miniaturas en la biblioteca", "Agente Bibliotecario", "..."],
 *   "mandatory": false
 * }
 */
data class AppUpdateInfo(
    val versionCode: Int,
    val versionName: String,
    val apkUrl: String,
    val changelog: List<String> = emptyList(),
    val mandatory: Boolean = false
)

/**
 * Comprueba si hay una versión nueva del APK y, si la hay, la descarga con
 * [DownloadManager] y lanza el instalador del sistema.
 *
 * Diseño:
 *  - Sin dependencias nuevas (org.json y DownloadManager vienen con Android).
 *  - Timeouts cortos y `runCatching`: un fallo de red NUNCA debe romper la app.
 *  - La URL del JSON y la del APK se pueden sobreescribir sin recompilar usando
 *    `adb shell setprop debug.forge.update_url <url>` (solo builds debug).
 *  - El APK va al directorio externo propio de la app (`Download/updates/`
 *    dentro de `getExternalFilesDir`) y se expone con el FileProvider que ya
 *    declaraba el manifest (con una ruta `external-files-path` en
 *    `file_paths.xml`), así que no hace falta ningún proveedor extra.
 *  - La descarga nunca va al almacenamiento interno privado (`files/`):
 *    `DownloadManager` no admite un destino `file://` ahí, `enqueue()` lanza
 *    una excepción y la descarga nunca empieza.
 */
object UpdateChecker {
    private const val TAG = "UpdateChecker"
    private const val PREF_NAME = "tallerui_updates"

    /**
     * Las preferencias del actualizador se llamaban `forge_updates`. Al renombrar la
     * app se heredan para no repetir la comprobación ya hecha ni la versión que el
     * usuario decidió saltarse.
     */
    private fun prefs(context: Context): android.content.SharedPreferences {
        val actuales = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        if (actuales.all.isNotEmpty()) return actuales
        val antiguas = context.getSharedPreferences("forge_updates", Context.MODE_PRIVATE)
        if (antiguas.all.isNotEmpty()) {
            val editor = actuales.edit()
            antiguas.all.forEach { (clave, valor) ->
                when (valor) {
                    is Long -> editor.putLong(clave, valor)
                    is Int -> editor.putInt(clave, valor)
                    is Boolean -> editor.putBoolean(clave, valor)
                    is Float -> editor.putFloat(clave, valor)
                    is String -> editor.putString(clave, valor)
                }
            }
            editor.apply()
        }
        return actuales
    }

    private const val PREF_LAST_CHECK = "last_check_millis"
    private const val PREF_SKIPPED_CODE = "skipped_version_code"
    private const val MIN_HOURS_BETWEEN_CHECKS = 6

    /**
     * URL del índice de versiones.
     *
     * Ajústala a tu repo: `raw.githubusercontent.com/<usuario>/<repo>/main/update.json`.
     * Si el archivo no existe todavía, el chequeo falla en silencio (así se puede
     * subir el código antes de crear el JSON).
     */
    /**
     * El manifiesto se publica junto al APK en cada release
     * (releases/latest/download/update.json), así que siempre coincide con el
     * versionCode del binario publicado y no hay que editarlo a mano.
     */
    const val DEFAULT_UPDATE_MANIFEST_URL =
        "https://github.com/Criptobox/disean-/releases/latest/download/update.json"

    private fun manifestUrl(context: Context): String = runCatching {
        if (BuildConfig.DEBUG) {
            val prop = System.getProperty("debug.forge.update_url")
                ?: readSystemProp("debug.forge.update_url")
            if (!prop.isNullOrBlank()) return prop
        }
        DEFAULT_UPDATE_MANIFEST_URL
    }.getOrDefault(DEFAULT_UPDATE_MANIFEST_URL)

    /** Los `setprop` no se pueden leer con System.getProperty; se leen con esta reflexión. */
    private fun readSystemProp(key: String): String? = runCatching {
        val clazz = Class.forName("android.os.SystemProperties")
        val get = clazz.getMethod("get", String::class.java)
        (get.invoke(null, key) as? String)?.takeIf { it.isNotBlank() }
    }.getOrNull()

    // ─────────────────────────── consulta ───────────────────────────

    /** Descarga y parsea `update.json`. Devuelve null si no hay red o el JSON es inválido. */
    suspend fun fetchLatest(context: Context): AppUpdateInfo? = withContext(Dispatchers.IO) {
        runCatching {
            val url = URL(manifestUrl(context))
            val connection = (url.openConnection() as HttpURLConnection).apply {
                connectTimeout = 8000
                readTimeout = 8000
                requestMethod = "GET"
                setRequestProperty("Cache-Control", "no-cache")
                instanceFollowRedirects = true
            }
            try {
                if (connection.responseCode !in 200..299) return@runCatching null
                val body = connection.inputStream.bufferedReader().use { it.readText() }
                parse(body)
            } finally {
                connection.disconnect()
            }
        }.getOrNull()
    }

    internal fun parse(body: String): AppUpdateInfo? = runCatching {
        val json = JSONObject(body)
        val code = json.optInt("versionCode", 0)
        val apk = json.optString("apkUrl", "")
        if (code <= 0 || apk.isBlank()) return null
        // El changelog llega como array, pero el workflow también lo escribe como
        // string: se aceptan los dos formatos para que el diálogo no salga vacío.
        val changelog: List<String> = json.optJSONArray("changelog")?.let { arr ->
            (0 until arr.length()).mapNotNull { arr.optString(it, "").takeIf(String::isNotBlank) }
        } ?: json.optString("changelog", "").takeIf(String::isNotBlank)?.let { listOf(it) }
            ?: emptyList()
        AppUpdateInfo(
            versionCode = code,
            versionName = json.optString("versionName", code.toString()),
            apkUrl = apk,
            changelog = changelog,
            mandatory = json.optBoolean("mandatory", false)
        )
    }.getOrNull()

    /** ¿Hay algo más nuevo que lo instalado? */
    fun isNewer(info: AppUpdateInfo?): Boolean =
        info != null && info.versionCode > BuildConfig.VERSION_CODE

    /** El usuario dijo "ahora no": no volvemos a molestar con esa misma versión. */
    fun isSkipped(context: Context, info: AppUpdateInfo): Boolean {
        val store = prefs(context)
        return store.getInt(PREF_SKIPPED_CODE, 0) >= info.versionCode
    }

    fun skip(context: Context, info: AppUpdateInfo) {
        prefs(context)
            .edit()
            .putInt(PREF_SKIPPED_CODE, info.versionCode)
            .apply()
    }

    /**
     * Chequeo automático con throttle: como máximo una vez cada 6 horas.
     * Pensado para llamarse desde `LaunchedEffect` al arrancar MainActivity.
     */
    suspend fun checkAutomatically(context: Context): AppUpdateInfo? {
        val store = prefs(context)
        val last = store.getLong(PREF_LAST_CHECK, 0L)
        val elapsedHours = (System.currentTimeMillis() - last) / (1000L * 60L * 60L)
        if (last > 0L && elapsedHours < MIN_HOURS_BETWEEN_CHECKS) return null
        val info = fetchLatest(context)
        store.edit().putLong(PREF_LAST_CHECK, System.currentTimeMillis()).apply()
        val newer = info?.takeIf { isNewer(it) } ?: return null
        return newer.takeUnless { isSkipped(context, it) }
    }

    // ─────────────────────────── descarga ───────────────────────────

    /**
     * Carpeta de los APK descargados: el directorio externo propio de la app
     * (`.../Android/data/<paquete>/files/Download/updates/`). `DownloadManager`
     * solo admite destinos en almacenamiento externo; si el almacenamiento
     * externo no está disponible, devuelve null y la descarga falla sin
     * romper la app.
     */
    private fun updatesDir(context: Context): File? =
        context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)
            ?.let { File(it, "updates") }

    private fun updatesApkFile(context: Context, versionName: String): File? =
        updatesDir(context)?.let { File(it, "TallerUI-$versionName.apk") }

    /**
     * Descarga el APK con DownloadManager (sobrevive a que el usuario cierre la app,
     * muestra progreso en la barra de notificaciones y respeta las políticas modernas)
     * y devuelve el id de la descarga para poder vigilarla.
     */
    fun downloadApk(context: Context, info: AppUpdateInfo): Long? = runCatching {
        val apkFile = updatesApkFile(context, info.versionName) ?: return@runCatching null
        if (apkFile.exists()) apkFile.delete()
        val request = DownloadManager.Request(Uri.parse(info.apkUrl)).apply {
            setTitle("TallerUI ${info.versionName}")
            setDescription("Descargando actualización…")
            setMimeType("application/vnd.android.package-archive")
            setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            // DownloadManager rechaza un destino file:// en el almacenamiento
            // interno privado (files/updates/): enqueue() lanza una excepción
            // y la descarga nunca empieza. El destino va al directorio
            // externo propio de la app, que DownloadManager sí admite.
            setDestinationInExternalFilesDir(
                context,
                Environment.DIRECTORY_DOWNLOADS,
                "updates/TallerUI-${info.versionName}.apk"
            )
            setAllowedOverMetered(true)
        }
        val manager = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
        manager.enqueue(request)
    }.getOrNull()

    /**
     * Lanza el instalador del sistema para el APK descargado.
     * Devuelve false si todavía no se puede instalar y hay que abrir la pantalla de permisos.
     */
    fun canInstallPackages(context: Context): Boolean =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.packageManager.canRequestPackageInstalls()
        } else {
            true
        }

    fun openInstallPermissionScreen(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            runCatching {
                context.startActivity(
                    Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES).apply {
                        data = Uri.parse("package:${context.packageName}")
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                )
            }
        }
    }

    /** Último APK descargado, o null si no hay ninguno en disco. */
    fun downloadedApk(context: Context): File? =
        updatesDir(context)?.listFiles()
            ?.filter { it.extension == "apk" }
            ?.maxByOrNull { it.lastModified() }

    /** Abre el instalador. Requiere que el usuario haya permitido instalar apps desconocidas. */
    /**
     * Authority real del FileProvider. El manifest la declara como
     * "${applicationId}.fileprovider", y el applicationId NO siempre coincide con el
     * packageName del Context (en esta app no coincide), así que se comprueba cuál
     * está registrada de verdad en vez de asumirlo.
     */
    private fun fileProviderAuthority(context: Context): String {
        val byPackage = "${context.packageName}.fileprovider"
        val byApplicationId = "${BuildConfig.APPLICATION_ID}.fileprovider"
        val registered = context.packageManager.resolveContentProvider(byApplicationId, 0) != null
        return if (registered) byApplicationId else byPackage
    }

    fun installApk(context: Context, apk: File): Boolean = runCatching {
        val uri = FileProvider.getUriForFile(context, fileProviderAuthority(context), apk)
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
        true
    }.getOrDefault(false)
}
