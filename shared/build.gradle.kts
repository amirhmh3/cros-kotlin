import org.jetbrains.compose.ExperimentalComposeLibrary

plugins {
    kotlin("multiplatform")
    id("com.android.library")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.native.cocoapods")
    id("app.cash.sqldelight") version "2.0.2"
    id("io.github.skeptick.libres") version "1.1.8" // برای مدیریت ریسورس‌ها
}

kotlin {
    androidTarget {
        compilations.all {
            kotlinOptions.jvmTarget = "19"
        }
    }

    jvm("desktop")

    js {
        browser()
        binaries.executable()
    }

    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "shared"
            isStatic = true
        }
    }

    cocoapods {
        version = "1.0.0"
        summary = "Shared KMM Module"
        homepage = "https://your-homepage.com"
        ios.deploymentTarget = "14.1"
        podfile = project.file("../iosApp/Podfile")
        framework {
            baseName = "shared"
            isStatic = true
        }
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(compose.runtime)
                implementation(compose.foundation)
                implementation(compose.material)
                implementation(compose.material3)
                @OptIn(ExperimentalComposeLibrary::class)
                implementation(compose.components.resources)

                // Libres
                implementation("io.github.skeptick.libres:libres-compose:1.1.8")

                // Voyager
                implementation("cafe.adriel.voyager:voyager-navigator:1.0.0-rc07")
                implementation("cafe.adriel.voyager:voyager-koin:1.0.0-rc07")

                // Image Loader
                implementation("io.github.qdsfdhvh:image-loader:1.4.1")

                // Napier Logger
                implementation("io.github.aakira:napier:2.6.1")

                // InsetsX
                implementation("dev.chrisbanes.insetter:insetter:0.6.1")

                // Ktor
                val ktorVersion = "2.3.4"
                implementation("io.ktor:ktor-client-core:$ktorVersion")
                implementation("io.ktor:ktor-client-content-negotiation:$ktorVersion")
                implementation("io.ktor:ktor-client-logging:$ktorVersion")
                implementation("io.ktor:ktor-serialization-kotlinx-json:$ktorVersion")

                // Serialization
                implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")

                // ✅ فقط core برای همه پلتفرم‌ها
                implementation("io.insert-koin:koin-core:3.5.6")

                // SQLDelight Runtime
                implementation("app.cash.sqldelight:runtime:2.0.2")
            }
        }

        val androidMain by getting {
            dependencies {
                api("androidx.activity:activity-compose:1.7.2")
                api("androidx.appcompat:appcompat:1.6.1")
                api("androidx.core:core-ktx:1.10.1")

                val ktorVersion = "2.3.4"

                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
                implementation("io.ktor:ktor-client-okhttp:$ktorVersion")
                implementation("app.cash.sqldelight:android-driver:2.0.2")
                implementation("io.insert-koin:koin-android:3.5.6")

                // ✅ اینجا جاش درسته
                implementation("io.insert-koin:koin-androidx-compose:3.5.6")
            }
        }


        val desktopMain by getting {
            dependencies {
                val ktorVersion = "2.3.4"
                implementation(compose.desktop.common)
                implementation(compose.desktop.currentOs)
                implementation("io.ktor:ktor-client-okhttp:$ktorVersion")
                implementation("app.cash.sqldelight:sqlite-driver:2.0.2")
            }
        }

        val jsMain by getting {
            dependencies {
                implementation(compose.html.core)
                implementation("app.cash.sqldelight:web-worker-driver:2.0.2")
                implementation(npm("@cashapp/sqldelight-sqljs-worker", "2.0.0"))
                implementation(npm("sql.js", "1.6.2"))
                implementation(devNpm("copy-webpack-plugin", "9.1.0"))
            }
        }

        val iosMain by creating {
            dependencies {
                val ktorVersion = "2.3.4"
                implementation("io.ktor:ktor-client-darwin:$ktorVersion")
                implementation("app.cash.sqldelight:native-driver:2.0.2")
                implementation("io.insert-koin:koin-core:3.5.6")
            }
        }
        val iosX64Main by getting { dependsOn(iosMain) }
        val iosArm64Main by getting { dependsOn(iosMain) }
        val iosSimulatorArm64Main by getting { dependsOn(iosMain) }
    }
}

android {
    namespace = "com.myapplication.common"
    compileSdk = 34

    sourceSets["main"].manifest.srcFile("src/androidMain/AndroidManifest.xml")
    sourceSets["main"].res.srcDirs("src/androidMain/res")

    defaultConfig {
        minSdk = 21
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_19
        targetCompatibility = JavaVersion.VERSION_19
    }
    kotlin {
        jvmToolchain(19)
    }
}

sqldelight {
    databases {
        create("MyDatabase") {
            packageName.set("com.example.db")
        }
    }
}
