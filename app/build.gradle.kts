plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.mobilemarket"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.mobilemarket"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.volley)
    dependencies {
        implementation("androidx.appcompat:appcompat:1.3.1")
        implementation("androidx.constraintlayout:constraintlayout:2.0.4")
        implementation("com.android.volley:volley:1.2.1")
        implementation("com.google.code.gson:gson:2.8.8")
        implementation("androidx.activity:activity:1.10.1'")


        // If you're using version catalogs (libs)
        implementation(libs.appcompat)
        implementation(libs.material)
        implementation(libs.activity)
        implementation(libs.constraintlayout)

        testImplementation(libs.junit)
        androidTestImplementation(libs.ext.junit)
        androidTestImplementation(libs.espresso.core)
    }

}