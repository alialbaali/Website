plugins {
    kotlin("multiplatform")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
}

group = "com.alialbaali"
version = "3.1.4"

repositories {
    google()
    mavenCentral()
}

kotlin {
    jvmToolchain(JavaVersion.VERSION_17.majorVersion.toInt())
    js {
        browser {
            testTask {
                testLogging.showStandardStreams = true
                useKarma {
                    useChromeHeadless()
                    useFirefox()
                }
            }
        }
        binaries.executable()
    }
    sourceSets {
        val jsMain by getting {
            dependencies {
                implementation("org.jetbrains.compose.html:html-core:1.13.0")
                implementation("org.jetbrains.compose.runtime:runtime:1.13.0")
            }
        }
    }
}