plugins { id("com.android.application") }
android {
    namespace = "com.ultralegend.resourcelibrarybrowser"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.ultralegend.resourcelibrarybrowser"
        minSdk = 26
        targetSdk = 36
        versionCode = 3
        versionName = "0.1.2"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.16.0")
}
