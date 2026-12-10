plugins { id("com.android.application") }

android {
    namespace = "com.machhar.blaster"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.machhar.blaster"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    // The game itself lives in /web so it can also run in a browser.
    sourceSets["main"].assets.srcDirs("../web")
    buildTypes {
        release { isMinifyEnabled = false }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
