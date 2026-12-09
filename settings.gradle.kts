pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        // Keep plugin repositories broad: Loom plugin transitives include Mojang
        // and MCP coordinates that do not share the plugin marker's group.
        maven("https://maven.kikugie.dev/releases")
        maven("https://maven.kikugie.dev/snapshots")
        maven("https://maven.fabricmc.net/")
        maven("https://maven.architectury.dev")
        maven("https://maven.minecraftforge.net")
        maven("https://maven.neoforged.net/releases/")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    id("gg.meza.stonecraft") version "1.10.14"
    id("dev.kikugie.stonecutter") version "0.10.1"
}

stonecutter {
    centralScript = "build.gradle.kts"
    kotlinController = true
    shared {
        fun minecraft(version: String, vararg loaders: String) {
            loaders.forEach { loader -> version("$version-$loader", version) }
        }

        minecraft("1.20.1", "fabric", "forge")
        minecraft("1.21.1", "fabric", "forge", "neoforge")

        vcsVersion = "1.20.1-fabric"
    }
    create(rootProject)
}

include("legacy-neoforge-1.20.1")
project(":legacy-neoforge-1.20.1").projectDir = file("platforms/legacy-neoforge-1.20.1")

rootProject.name = "chestwise"
