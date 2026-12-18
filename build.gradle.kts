plugins {
	id("net.fabricmc.fabric-loom-remap")
	`maven-publish`
}

repositories {
	exclusiveContent {
		forRepository {
			maven {
				name = "Modrinth"
				url = uri("https://api.modrinth.com/maven")
			}
		}
		filter {
			includeGroup("maven.modrinth")
		}
	}
}

loom {
	splitEnvironmentSourceSets()

	mods {
		register("mfca") {
			sourceSet(sourceSets.main.get())
			sourceSet(sourceSets.getByName("client"))
		}
	}
}

dependencies {
	// To change the versions see the gradle.properties file
	minecraft("com.mojang:minecraft:${providers.gradleProperty("minecraft_version").get()}")
    mappings(loom.officialMojangMappings())
	modImplementation("net.fabricmc:fabric-loader:${providers.gradleProperty("loader_version").get()}")

	// Fabric API. This is technically optional, but you probably want it anyway.
	modImplementation("net.fabricmc.fabric-api:fabric-api:${providers.gradleProperty("fabric_api_version").get()}")

	modImplementation("maven.modrinth:1W98a849:${rootProject.property("mca_version")}")
}


tasks.processResources {
	val modVersion = project.version.toString()
	val mcaVersion = providers.gradleProperty("mca_version").get()

	val expansionProperties = mapOf(
		"version" to modVersion,
		"mca_version" to mcaVersion
	)

	inputs.properties(expansionProperties)

	filesMatching("fabric.mod.json") {
		expand(expansionProperties)
	}
}

val modId = providers.gradleProperty("mod_id").get()
val modVersion = project.version.toString()

tasks.named("remapJar") {
	(this as AbstractArchiveTask).archiveBaseName.set(modId)
	this.archiveVersion.set("$modVersion-fabric")
}

tasks.withType<JavaCompile>().configureEach {
	options.release = 17
}

java {
	withSourcesJar()

	sourceCompatibility = JavaVersion.VERSION_17
	targetCompatibility = JavaVersion.VERSION_17
}

tasks.jar {
	val projectName = project.name

	from("LICENSE") {
		rename { fileName ->
			"${fileName}_$projectName"
		}
	}
}

// configure the maven publication
publishing {
	publications {
		register<MavenPublication>("mavenJava") {
			from(components["java"])
		}
	}

	// See https://docs.gradle.org/current/userguide/publishing_maven.html for information on how to set up publishing.
	repositories {
		// Add repositories to publish to here.
		// Notice: This block does NOT have the same function as the block in the top level.
		// The repositories here will be used for publishing your artifact, not for
		// retrieving dependencies.
	}
}
