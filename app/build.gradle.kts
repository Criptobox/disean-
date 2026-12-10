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
        versionCode = 14
        versionName = "1.9.3"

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

  // El CI compila y publica el tipo "release": R8/minify activado y la MISMA firma
  // estable que debug, así el APK nuevo se instala encima del anterior sin
  // desinstalar ni perder proyectos. `assembleDebug` sigue existiendo para desarrollo.
  buildTypes {
    release {
      isCrunchPngs = false
      // R8: el APK publicado deja de ser debuggable y pesa menos. Las reglas están
      // en proguard-rules.pro; si algo se rompe en un móvil real, el rollback
      // inmediato es volver a `isMinifyEnabled = false`.
      isMinifyEnabled = true
      isShrinkResources = true
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      // Misma firma estable (ver signingConfigs.debugConfig) para no romper la
      // actualización in-place. Solo si existe el keystore de subida de AI Studio
      // con sus contraseñas en el entorno se usa ese.
      val uploadKeyPath = System.getenv("KEYSTORE_PATH") ?: "${rootDir}/my-upload-key.jks"
      val uploadKeyReady = file(uploadKeyPath).exists() &&
          !System.getenv("STORE_PASSWORD").isNullOrBlank() &&
          !System.getenv("KEY_PASSWORD").isNullOrBlank()
      signingConfig = if (uploadKeyReady) {
        signingConfigs.getByName("release")
      } else {
        signingConfigs.getByName("debugConfig")
      }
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
    resValues = true
  }
  testOptions { unitTests { isIncludeAndroidResources = true } }
  sourceSets {
    // Esquemas de Room exportados por KSP: disponibles como assets para los
    // tests de migración (MigrationTestHelper) cuando se escriban.
    getByName("test") { assets.srcDir("$projectDir/schemas") }
  }
  dependenciesInfo {
    includeInApk = false
    includeInBundle = true
  }
}

// Room: exporta el esquema de cada versión de la base a app/schemas/. Con los JSON
// en el repo se ven los cambios de esquema en el diff de cada PR y se pueden
// escribir tests de migración. Al subir `version`, compromete el JSON nuevo que
// genere el build.
ksp {
  arg("room.schemaLocation", "$projectDir/schemas")
}

// Configure the Secrets Gradle Plugin to use .env and .env.example files
// to match the convention used in Web projects.
secrets {
  propertiesFileName = ".env"
  defaultPropertiesFileName = ".env.example"
  ignoreList.add("FIREBASE_APPCHECK_DEBUG_TOKEN")
    ignoreList.add("RECAPTCHA_SITE_KEY")
}

// El plugin solo se aplica si existe google-services.json (mas arriba), asi que
// no se configura su extension aqui: el tipo GoogleServicesExtension no esta en
// el classpath del script y romperia la compilacion. Con el archivo presente,
// el plugin usa sus valores por defecto.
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
   implementation(libs.okhttp)
implementation(libs.securityCrypto)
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
