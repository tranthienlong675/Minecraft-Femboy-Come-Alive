import org.jetbrains.kotlin.gradle.utils.extendsFrom

plugins {
    id("com.gradleup.shadow")
}

repositories {
    maven {
        name = "NeoForged"
        url = uri("https://maven.neoforged.net/releases")
    }

    maven {
        name = "Conczin"
        url = uri("https://maven.conczin.net/Artifacts/")
    }
}

architectury {
    platformSetupLoomIde()
    neoForge()
}

val common: Configuration by configurations.creating {
    isCanBeResolved = true
    isCanBeConsumed = false
}

val shadowBundle: Configuration by configurations.creating {
    isCanBeResolved = true
    isCanBeConsumed = false
}

val developmentNeoForge: Configuration by configurations.getting

configurations {
    compileOnly.configure { extendsFrom(common) }
    runtimeOnly.configure { extendsFrom(common) }
    developmentNeoForge.extendsFrom(common)
}

dependencies {
    neoForge("net.neoforged:neoforge:${rootProject.property("neoforge_version")}")

    // Architectury API. This is optional, and you can comment it out if you don't need it.
    modImplementation("dev.architectury:architectury-neoforge:${rootProject.property("architectury_api_version").toString()}")

    common(project(":common", "namedElements")) {
        isTransitive = false
    }

    shadowBundle(project(":common", "transformProductionNeoForge")){
        isTransitive = false
    }

//    implementation("net.conczin.mca:mca-neoforge:${rootProject.property("mca_version")}")
    implementation("net.conczin.mca:mca-common:${rootProject.property("mca_version")}")
}

tasks.processResources {
    inputs.property ("version", project.version)

    filesMatching("META-INF/neoforge.mods.toml") {
        expand(
            mutableMapOf(
                "version" to inputs.properties["version"],
                "mod_id" to rootProject.property("mod_id"),
                "mod_name" to rootProject.property("mod_name"),
                "architectury" to rootProject.property("architectury_api_version"),
                "minecraft_version" to rootProject.property("minecraft_version"),
                "mca_version" to rootProject.property("mca_version")
            )
        )
    }
}

tasks.shadowJar {
    configurations = listOf(project.configurations.named("shadowBundle").get())
    archiveBaseName.set("${rootProject.property("mod_id")}")
    archiveVersion.set("${rootProject.property("mod_version")}-neoforge")
    archiveClassifier.set("dev-shadow")
}

tasks.remapJar {
    inputFile.set(tasks.shadowJar.flatMap { it.archiveFile })
    archiveBaseName.set("${rootProject.property("mod_id")}")
    archiveVersion.set("${rootProject.property("mod_version")}-neoforge")
    archiveClassifier.set("")
}