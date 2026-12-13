plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "tf.trom.lustrum"
    compileSdk = 35

    defaultConfig {
        applicationId = "tf.trom.lustrum"
        minSdk = 30
        targetSdk = 35
        versionCode = 10
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        versionName = "0.9.1"
    }

    // Semnare release: DOAR din variabile de mediu (LUSTRUM_KEYSTORE, LUSTRUM_STORE_PASS, LUSTRUM_KEY_PASS, LUSTRUM_KEY_ALIAS).
    // Fără ele, build-ul se semnează cu cheia debug Android și iese ca "lustrum-test-INSECURE.apk":
    // nu se instalează peste o versiune publicată și nu se distribuie. Nicio cheie nu este păstrată în repo.
    val ksPath: String? = System.getenv("LUSTRUM_KEYSTORE")
    val ksStorePass: String? = System.getenv("LUSTRUM_STORE_PASS")
    val ksKeyPass: String? = System.getenv("LUSTRUM_KEY_PASS")
    val ksAlias: String? = System.getenv("LUSTRUM_KEY_ALIAS")
    val hasReleaseKey = !ksPath.isNullOrBlank() && file(ksPath).isFile &&
        !ksStorePass.isNullOrEmpty() && !ksKeyPass.isNullOrEmpty() && !ksAlias.isNullOrBlank()

    signingConfigs {
        if (hasReleaseKey) {
            create("release") {
                storeFile = file(ksPath!!)
                storePassword = ksStorePass
                keyAlias = ksAlias
                keyPassword = ksKeyPass
            }
        }
    }

    testOptions { unitTests.isReturnDefaultValues = true }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = if (hasReleaseKey) signingConfigs.getByName("release") else signingConfigs.getByName("debug")
        }
    }

    if (!hasReleaseKey) {
        applicationVariants.all {
            if (buildType.name == "release") {
                outputs.all {
                    (this as com.android.build.gradle.internal.api.BaseVariantOutputImpl).outputFileName =
                        "lustrum-test-INSECURE.apk"
                }
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true }
}

dependencies {
    implementation("androidx.work:work-runtime-ktx:2.9.1")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test:runner:1.6.2")
    androidTestImplementation("androidx.test:core-ktx:1.6.1")
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.exifinterface:exifinterface:1.3.7")
}
