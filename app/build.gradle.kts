
plugins {
    id("com.android.application")
}

android {
    namespace = "com.chalak.store"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.chalak.store"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    testOptions {
        unitTests.isReturnDefaultValues = true
    }
}

dependencies {
    implementation("androidx.core:core:1.15.0")

    testImplementation("junit:junit:4.13.2")
}
