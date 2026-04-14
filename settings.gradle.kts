pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        intellijPlatform {
            defaultRepositories()
        }
    }
}

plugins {
    id("org.jetbrains.intellij.platform") version "2.1.0"
}

rootProject.name = "WavestormJetBrainsTheme"
