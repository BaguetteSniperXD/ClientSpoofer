rootProject.name = "ClientSpoofer"

include("server")

pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net")
        gradlePluginPortal()
    }
}
