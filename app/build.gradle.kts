plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.dj.android.learning.record"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.dj.android.learning.record"
        minSdk = 23
        targetSdk = 35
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    // 旧方法
    /*packagingOptions {
        resources {
            excludes += '/META-INF/{LICENSE.md,NOTICE.md}'
        }
    }*/

    // 新方法
    packaging {
        resources {
            excludes += "/META-INF/{LICENSE.md,NOTICE.md}"
        }
    }

    sourceSets {
        getByName("main") {
            jniLibs.srcDirs("src/main/jniLibs")
        }
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // https://mvnrepository.com/artifact/jakarta.mail/jakarta.mail-api
//    compileOnly("jakarta.mail:jakarta.mail-api:2.1.3")

    // https://mvnrepository.com/artifact/com.sun.mail/jakarta.mail
    implementation("com.sun.mail:jakarta.mail:2.0.1")

    // https://mvnrepository.com/artifact/net.zetetic/android-database-sqlcipher
//    implementation("net.zetetic:android-database-sqlcipher:4.5.4")
//
//    // https://mvnrepository.com/artifact/androidx.sqlite/sqlite
//    runtimeOnly("androidx.sqlite:sqlite:2.4.0")

    // https://mvnrepository.com/artifact/com.tencent.wcdb/main
    implementation("com.tencent.wcdb:main:2.1.6")

    // https://mvnrepository.com/artifact/com.tencent.wcdb/annotation
    implementation("com.tencent.wcdb:annotation:2.1.6")

    // https://mvnrepository.com/artifact/com.tencent.wcdb/compat
    implementation("com.tencent.wcdb:compat:2.1.6")

    // https://mvnrepository.com/artifact/org.jetbrains/annotations
//    implementation("org.jetbrains:annotations:24.1.0")

    //declaring arbitrary files as dependencies
    implementation(files("src/main/libs/tpns-baseapi-sdk-1.4.4.3.jar"))
    implementation(files("src/main/libs/tpns-core-sdk-1.4.4.3.jar"))
    implementation(files("src/main/libs/tpns-inmsg-sdk-1.4.4.3.jar"))
    implementation(files("src/main/libs/tpns-mqttchannel-sdk-1.4.4.3.jar"))
    implementation(files("src/main/libs/tpns-mqttv3-sdk-1.4.4.3.jar"))
}