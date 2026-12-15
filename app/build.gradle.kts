plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.uteq.navigationviewuteq"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.uteq.navigationviewuteq"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.material)

    // Librerías de la práctica de NavigationView
    implementation(libs.androidx.drawerlayout)
    implementation(libs.androidx.navigation.fragment)
    implementation(libs.androidx.navigation.ui)
    implementation(libs.circleimageview)
}
