import com.android.build.api.dsl.ApplicationExtension

// One build file for all the lab apps. The code printed on the website is
// included straight from these folders, so `./gradlew assembleDebug` is the
// test that every listing students copy still compiles.
plugins {
    id("com.android.application") version "9.3.1" apply false
}

val packages = mapOf(
    "exp02-firstapp" to "com.example.firstapp",
    "exp03-addtwonumbers" to "com.example.addtwonumbers",
    "exp04-toastcounter" to "com.example.toastcounter",
    "exp05-loginintent" to "com.example.loginintent",
    "exp06-factorialintent" to "com.example.factorialintent",
    "exp07-layoutgallery" to "com.example.layoutgallery",
    "exp08-registrationform" to "com.example.registrationform",
    "exp09-websiteview" to "com.example.websiteview",
    "exp10-savedprofile" to "com.example.savedprofile",
    "exp11-savednote" to "com.example.savednote",
    "exp12-studentrecords" to "com.example.studentrecords",
    "exp13-localpage" to "com.example.localpage",
    "exp14-htmlcard" to "com.example.htmlcard",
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
        if (project.name in listOf("exp13-localpage", "exp14-htmlcard")) {
            "implementation"("androidx.webkit:webkit:1.14.0")
        }
    }
}
