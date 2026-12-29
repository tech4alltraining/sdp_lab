pluginManagement {
    repositories { google(); mavenCentral(); gradlePluginPortal() }
}
dependencyResolutionManagement {
    repositories { google(); mavenCentral() }
}
rootProject.name = "sdp-lab-code"

// Every folder that contains src/main/java is one small app.
rootDir.listFiles()!!
    .filter { File(it, "src/main/java").isDirectory }
    .sorted()
    .forEach { include(":${it.name}") }
