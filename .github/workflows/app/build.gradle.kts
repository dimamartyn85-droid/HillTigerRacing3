
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.hilltiger.racing"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.hilltiger.racing"
        minSdk = 23
        targetSdk = 35
        versionCode = 3
        versionName = "3.0"
    }
}
