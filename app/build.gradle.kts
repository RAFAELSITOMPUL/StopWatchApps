plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.stopwatchapps"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.stopwatchapps"
        minSdk = 24
        targetSdk = 36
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
    // UI Dasar
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.13.0")
    implementation("androidx.activity:activity:1.12.2")
    implementation("androidx.constraintlayout:constraintlayout:2.2.1")
    
    // 🔥 Third Party Libraries (Sesuai Fitur)
    implementation("com.airbnb.android:lottie:6.4.0")              // Animasi Stopwatch/Timer
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")      // Grafik Statistik Harian
    implementation("com.mikhaellopez:circularprogressbar:3.1.0") // Visual Timer Bulat
    implementation("com.github.GrenderG:Toasty:1.5.2")              // Notifikasi Toast Custom
    implementation("com.jakewharton.timber:timber:5.0.1")          // Logger Pro (Hemat Baterai/Debug)
    implementation("org.greenrobot:eventbus:3.3.1")            // Komunikasi antar komponen
    implementation("com.github.bumptech.glide:glide:4.16.0")       // Loading Gambar/Icon
    
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
}
