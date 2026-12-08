import com.google.gms.googleservices.GoogleServicesPlugin.MissingGoogleServicesStrategy
import java.util.Base64

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.google.devtools.ksp)
  alias(libs.plugins.secrets)
    alias(libs.plugins.google.services) apply false
  // El plugin de google-services se aplica CONDICIONALMENTE más abajo:
  // depende de un archivo que no vive en el repo (ver más abajo).
}

// ─────────────────────────────────────────────────────────────────────────────
// Firebase: configuración FUERA del repositorio
//
// `app/google-services.json` contiene la API key de Firebase del proyecto. Estuvo
// versionado en este repo, y como el repo es público esa clave quedó expuesta en el
// historial de git (no basta con borrar el archivo: hay que rotarla).
//
// Desde aquí se busca el archivo en tres sitios, en este orden:
//   1. app/google-services.json          → tu copia local, ignorada por git
//   2. $GOOGLE_SERVICES_JSON             → ruta que apunte el CI
//   3. desde el secreto GOOGLE_SERVICES_JSON (base64) que inyecta el workflow
//
// Si no aparece ninguno, el plugin NO se aplica y la app compila igual: Firebase AI
// Logic queda sin configurar y los agentes avisan en vez de reventar. Así el repo
// clonado sin credenciales sigue construyendo.
// ─────────────────────────────────────────────────────────────────────────────
val googleServicesFile: File? = run {
    val local = file("google-services.json")
    if (local.exists()) return@run local
    val fromEnv = System.getenv("GOOGLE_SERVICES_JSON")
    if (!fromEnv.isNullOrBlank() && file(fromEnv).exists()) return@run file(fromEnv)
    val b64 = System.getenv("GOOGLE_SERVICES_JSON_BASE64")
    if (!b64.isNullOrBlank()) {
        val tmp = layout.buildDirectory.file("google-services.json").get().asFile
        tmp.parentFile.mkdirs()
                tmp.writeText(String(Base64.getDecoder().decode(b64)))
        return@run tmp
    }
    null
}

if (googleServicesFile != null) {
    apply(plugin = "com.google.gms.google-services")
} else {
    logger.lifecycle(
        "TallerUI: sin google-services.json — Firebase AI Logic desactivado. " +
        "Los agentes avisarán al usarse. Ver README ▸ Credenciales."
    )
}

android {
  namespace = "com.example"
  compileSdk { version = release(36) { minorApiLevel = 1 } }

  defaultConfig {
    applicationId = "com.aistudio.forgestudio.krmqvx"
    minSdk = 24
    targetSdk = 36
            versionCode = 10
    versionName = "1.8"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

    // La site key de reCAPTCHA tampoco vive en el repo: se inyecta al compilar
    // (env RECAPTCHA_SITE_KEY o -PRECAPTCHA_SITE_KEY=...). Si falta, queda vacía y
    // AppCheckHelper lo registra como error sin romper el arranque.
    val recaptchaKey = System.getenv("RECAPTCHA_SITE_KEY")
      ?: (project.findProperty("RECAPTCHA_SITE_KEY") as String?)
      ?: ""
    resValue("string", "recaptcha_site_key", recaptchaKey)
  }

  // Do not remove or modify these signingConfigs. They are necessary for building, installing,
  // and updating Android apps in AI Studio.
  signingConfigs {
    create("release") {
      val keystorePath = System.getenv("KEYSTORE_PATH") ?: "${rootDir}/my-upload-key.jks"
      storeFile = file(keystorePath)
      storePassword = System.getenv("STORE_PASSWORD")
      keyAlias = "upload"
      keyPassword = System.getenv("KEY_PASSWORD")
    }
    // Firma ESTABLE. Usa una sola clave para todas las compilaciones para que cada APK
    // se pueda instalar encima del anterior sin desinstalar. Si el keystore no existe
    // (por ejemplo al clonar sin él), se cae a debug.keystore para no romper el build.
    create("debugConfig") {
      val stable = file("${rootDir}/forgestudio.keystore")
      if (stable.exists()) {
        storeFile = stable
        storePassword = "forgestudio"
        keyAlias = "forgestudio"
        keyPassword = "forgestudio"
      } else {
        storeFile = file("${rootDir}/debug.keystore")
        storePassword = "android"
        keyAlias = "androiddebugkey"
        keyPassword = "android"
      }
    }
  }

  // Solo se compila el tipo "debug": el release no se usa (requiere keystore de subida)
  // y así el build hace la mitad de trabajo.
  buildTypes {
    release {
      isCrunchPngs = false
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      // Do not remove or modify this signingConfig assignment. It is necessary for Android apps in
      // AI Studio.
      signingConfig = signingConfigs.getByName("release")
    }
    debug {
      // Do not remove or modify this signingConfig assignment. It is necessary for Android apps in
      // AI Studio.
      signingConfig = signingConfigs.getByName("debugConfig")
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  buildFeatures {
    compose = true
    buildConfig = true
  }
  testOptions { unitTests { isIncludeAndroidResources = true } }
  dependenciesInfo {
    includeInApk = false
    includeInBundle = true
  }
}

// Configure the Secrets Gradle Plugin to use .env and .env.example files
// to match the convention used in Web projects.
secrets {
  propertiesFileName = ".env"
  defaultPropertiesFileName = ".env.example"
  ignoreList.add("FIREBASE_APPCHECK_DEBUG_TOKEN")
}

// Si el plugin no se aplicó (no hay google-services.json), su extensión no existe y
// tocar `googleServices {}` rompería la configuración. Por eso va condicionado.
if (googleServicesFile != null) {
    configure<com.google.gms.googleservices.GoogleServicesExtension> {
        missingGoogleServicesStrategy =
            com.google.gms.googleservices.GoogleServicesPlugin.MissingGoogleServicesStrategy.WARN
    }
}

// Some unused dependencies are commented out below instead of being removed.
// This makes it easy to add them back in the future if needed.
dependencies {
  implementation(platform(libs.androidx.compose.bom))
  implementation(platform(libs.firebase.bom))
  // implementation(libs.accompanist.permissions)
  implementation(libs.androidx.activity.compose)
  // implementation(libs.androidx.camera.camera2)
  // implementation(libs.androidx.camera.core)
  // implementation(libs.androidx.camera.lifecycle)
  // implementation(libs.androidx.camera.view)
  implementation(libs.androidx.compose.material.icons.core)
  implementation(libs.androidx.compose.material.icons.extended)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.core.ktx)
  // implementation(libs.androidx.datastore.preferences)
  implementation(libs.androidx.lifecycle.runtime.compose)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  implementation(libs.androidx.lifecycle.viewmodel.compose)
  // implementation(libs.androidx.navigation.compose)
  implementation(libs.androidx.room.ktx)
  implementation(libs.androidx.room.runtime)
  // implementation(libs.coil.compose)
  // implementation(libs.converter.moshi)
  // Versión explícita, por encima del BOM: a partir de 18.x el SDK trae
  // Tool.googleSearch() y urlContext, que es lo que permite que los agentes
  // BUSQUEN EN LA WEB sin meter ninguna API key en el dispositivo.
  implementation("com.google.firebase:firebase-ai:18.2.0")
  // implementation(libs.firebase.firestore)

  // implementation(libs.firebase.auth)
  // implementation(libs.androidx.credentials)
  // implementation(libs.androidx.credentials.play.services)
  // implementation(libs.googleid)
  implementation(libs.firebase.appcheck.recaptcha)
  implementation(libs.firebase.appcheck.debug)
  implementation(libs.kotlinx.coroutines.android)
  implementation(libs.kotlinx.coroutines.core)
  // implementation(libs.logging.interceptor)
  // implementation(libs.moshi.kotlin)
  // implementation(libs.okhttp)
  // implementation(libs.play.services.location)
  // implementation(libs.retrofit)
  testImplementation(libs.androidx.compose.ui.test.junit4)
  testImplementation(libs.androidx.core)
  testImplementation(libs.androidx.junit)
  testImplementation(libs.junit)
  testImplementation(libs.kotlinx.coroutines.test)
  testImplementation(libs.robolectric)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.runner)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
  debugImplementation(libs.androidx.compose.ui.tooling)
  "ksp"(libs.androidx.room.compiler)
  // "ksp"(libs.moshi.kotlin.codegen)
}
