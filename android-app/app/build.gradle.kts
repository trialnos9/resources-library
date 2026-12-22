plugins { id("com.android.application") }
android {
    namespace = "com.ultralegend.resourcelibrarybrowser"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.ultralegend.resourcelibrarybrowser"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.16.0")
}
