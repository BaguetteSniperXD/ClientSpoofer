plugins {
    alias(libs.plugins.fabric.loom)
}

group = rootProject.group
version = rootProject.version

dependencies {
    minecraft(libs.minecraft)
    implementation(libs.fabric.loader)
    implementation(libs.fabric.api)
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

tasks {
    compileJava {
        options.encoding = "UTF-8"
        options.release = 25
    }

    processResources {
        filesMatching("fabric.mod.json") {
            expand(mapOf(
                "version" to project.version,
                "minecraft_version" to libs.versions.minecraft.get()
            ))
        }
    }

    jar {
        archiveBaseName = "ClientSpoofer-Server-${libs.versions.minecraft.get()}"
    }
}
