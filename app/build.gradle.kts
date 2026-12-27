plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.xpanmode.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.xpanmode.app"
        minSdk = 29          // Camera2 physical camera id (API 28+) + MediaStore scoped storage (API 29+)
        targetSdk = 34
        versionCode = 73
        versionName = "8.0 Noel"
    }

    // Keystore cố định nằm trong repo: mọi bản build (GitHub Actions hay máy bạn) đều ký cùng một chữ ký,
    // nên cài đè (update) không còn báo xung đột chữ ký.


    buildTypes {
        debug {
            isMinifyEnabled = false
            isShrinkResources = false
            isDebuggable = true
            isJniDebuggable = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            isDebuggable = false
            isJniDebuggable = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // Không nhúng cây thư viện vào APK để hạn chế lộ metadata khi dịch ngược
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    // Loại bỏ metadata Kotlin & tệp phiên bản không cần thiết khỏi APK
    packaging {
        resources {
            excludes += listOf(
                "META-INF/*.kotlin_module",
                "META-INF/*.version",
                "META-INF/com.android.tools/**",
                "DebugProbesKt.bin",
                "kotlin-tooling-metadata.json",
                "kotlin/**"
            )
        }
    }

    applicationVariants.all {
        val vName = versionName
        outputs.all {
            val out = this as? com.android.build.gradle.internal.api.BaseVariantOutputImpl
            out?.outputFileName = "Hassle Kam. $vName.apk"
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.exifinterface:exifinterface:1.3.7")
}
