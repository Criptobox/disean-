# Reglas de R8/ProGuard de TallerUI (release con isMinifyEnabled = true).
#
# Las librerías principales (Firebase, Room, Compose, Tink/security-crypto)
# traen sus reglas consumer dentro de sus AAR. Aquí solo va lo específico del
# proyecto.

# Trazas legibles si algo revienta en un móvil real: línea de código y archivo.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# OkHttp puede usar Conscrypt/OpenJSSE/BouncyCastle si están en el classpath:
# en Android no lo están y R8 avisaría; se silencia la advertencia.
-dontwarn org.conscrypt.**
-dontwarn org.openjsse.**
-dontwarn org.bouncycastle.**
-dontwarn org.slf4j.**

# El recurso @string/recaptcha_site_key se busca por nombre en tiempo de
# ejecución (AppCheckHelper usa resources.getIdentifier), así que el reductor
# de recursos lo eliminaría si nadie lo referencia de forma estática.
# Complemento de res/raw/keep.xml.
