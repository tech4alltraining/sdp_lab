import com.android.build.api.dsl.ApplicationExtension

// One build file for all the lab apps. The code printed on the website is
// included straight from these folders, so `./gradlew assembleDebug` is the
// test that every listing students copy still compiles.
plugins {
    id("com.android.application") version "9.3.1" apply false
}

val packages = mapOf(
    "exp01-firstapp" to "com.example.firstapp",
    "exp02-numbertoast" to "com.example.numbertoast",
    "exp03-factorialintent" to "com.example.factorialintent",
    "exp04-registrationform" to "com.example.registrationform",
    "exp05-websiteview" to "com.example.websiteview",
    "exp06-savednotes" to "com.example.savednotes",
)

subprojects {
    apply(plugin = "com.android.application")

    extensions.configure<ApplicationExtension> {
        val module = project.name
        // Demos all use the students' "Playground" package.
        namespace = packages[module] ?: "com.example.playground"
        compileSdk = 36
        defaultConfig {
            applicationId = packages[module]
                ?: "com.example.playground.${module.replace("-", "_")}"
            minSdk = 24
            targetSdk = 36
            versionCode = 1
            versionName = "1.0"
        }
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_11
            targetCompatibility = JavaVersion.VERSION_11
        }
        sourceSets.getByName("main") {
            // Shared theme, colours and (for one-screen demos) manifest.
            res.directories.add("$rootDir/shared/res")
            if (!project.file("src/main/AndroidManifest.xml").exists()) {
                manifest.srcFile("$rootDir/shared/AndroidManifest.xml")
            }
        }
    }

    dependencies {
        "implementation"("androidx.appcompat:appcompat:1.7.1")
        "implementation"("com.google.android.material:material:1.13.0")
        "implementation"("androidx.activity:activity:1.11.0")
        "implementation"("androidx.constraintlayout:constraintlayout:2.2.1")
    }
}
