plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    kotlin("kapt")
    id("com.google.dagger.hilt.android")
    id("com.google.gms.google-services")
    id("kotlin-parcelize")
}

android {
    namespace = "com.tuilaBao03.pingme"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.tuilaBao03.pingme"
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    val versions: Map<String, String> by project

    implementation(project(":domain"))
    implementation(project(":data"))
    implementation(project(":shared"))

    implementation(platform("com.google.firebase:firebase-bom:34.1.0"))
    implementation("com.google.firebase:firebase-analytics")
    //Retrofit - Demo
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")
    implementation("com.google.code.gson:gson:2.10.1")
    implementation("com.squareup.retrofit2:converter-scalars:2.9.0")
    //Hilt
    implementation("com.google.dagger:hilt-android:${versions["hilt"]}")
    kapt("com.google.dagger:hilt-android-compiler:${versions["hilt"]}")
    // Kotlin
    implementation("androidx.activity:activity-ktx:${versions["activity"]}")
    //Navigation
    val navVersion = "2.7.7"
    implementation("androidx.navigation:navigation-fragment-ktx:$navVersion")
    implementation("androidx.navigation:navigation-ui-ktx:$navVersion")
    //Round image
    implementation("com.makeramen:roundedimageview:2.3.0")
    //Glide
    implementation("com.github.bumptech.glide:glide:4.16.0")
    implementation("io.coil-kt:coil:2.3.0")
    implementation("io.coil-kt:coil-base:2.3.0")
    //Event bus
    implementation("org.greenrobot:eventbus:3.3.1")

}