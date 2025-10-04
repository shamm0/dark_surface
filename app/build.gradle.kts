plugins {
    id("com.android.application")
    kotlin("android")
}

android {
    namespace = "com.example.dark_surface"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.dark_surface"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

	kotlin {
		jvmToolchain(21)
	}

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.9.25")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
	implementation("androidx.recyclerview:recyclerview:1.3.1")
}
