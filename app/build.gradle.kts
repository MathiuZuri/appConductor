plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)

    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
    alias(libs.plugins.room)

    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.appconductor"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.appconductor"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // ---- BuildConfig (carga secretos desde gradle.properties)
    val neonJdbcUrl   = project.findProperty("NEON_JDBC_URL") as String? ?: ""
    val neonDbUser    = project.findProperty("NEON_DB_USER") as String? ?: ""
    val neonDbPassB64 = project.findProperty("NEON_DB_PASS_B64") as String? ?: ""

    buildTypes {
        debug {
            buildConfigField("String", "NEON_JDBC_URL", "\"$neonJdbcUrl\"")
            buildConfigField("String", "NEON_DB_USER", "\"$neonDbUser\"")
            buildConfigField("String", "NEON_DB_PASS_B64", "\"$neonDbPassB64\"")
        }
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            buildConfigField("String", "NEON_JDBC_URL", "\"$neonJdbcUrl\"")
            buildConfigField("String", "NEON_DB_USER", "\"$neonDbUser\"")
            buildConfigField("String", "NEON_DB_PASS_B64", "\"$neonDbPassB64\"")
        }
    }

    // Java/Kotlin
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }

    // Compose
    buildFeatures {
        compose = true
        buildConfig = true}

    // Evita conflictos de recursos de JARs del driver JDBC
    packaging {
        resources {
            // En KTS usa add(...) o un setOf(...)
            excludes.add("META-INF/LICENSE*")
            excludes.add("META-INF/NOTICE*")
            excludes.add("META-INF/versions/**")
        }
    }
}

room {
    schemaDirectory("$projectDir/schemas")
}

dependencies {
    implementation(libs.osmdroid.android)

    implementation(libs.kotlinx.serialization.json)

    // --- Compose / AndroidX / Maps / Room / Hilt
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.navigation.compose)

    implementation(libs.play.services.maps)
    implementation(libs.play.services.location)
    implementation(libs.maps.compose)

    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.lifecycle.service)
    ksp(libs.androidx.room.compiler)

    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    implementation(libs.androidx.hilt.navigation.compose)
    implementation(libs.androidx.hilt.work)

    // --- JDBC driver de PostgreSQL (Neon)
    implementation(libs.postgresql)

    // --- WorkManager base
    implementation(libs.androidx.work.runtime.ktx)

    implementation(libs.androidx.datastore.preferences)
}