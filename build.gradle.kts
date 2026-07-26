plugins {
    id("net.neoforged.moddev")
}

val modId = "oretransmuter"

base.archivesName = modId
version = "1.0.0"
group = "com.oretransmuter"

java {
    toolchain.languageVersion = JavaLanguageVersion.of(25)
    withSourcesJar()
}

sourceSets {
    main {
        resources.srcDir(file("src/generated/resources"))
    }
}

neoForge {
    version = "26.1.2.87"

    mods {
        create(modId) {
            sourceSet(sourceSets.main.get())
        }
    }

    runs {
        configureEach {
            sourceSet = sourceSets.main.get()
        }

        create("client") {
            client()
            gameDirectory = file("run/client")
        }

        create("server") {
            server()
            gameDirectory = file("run/server")
        }

        create("data") {
            serverData()
            gameDirectory = file("run/data")
        }
    }
}

tasks {
    withType<JavaCompile> {
        options.encoding = "UTF-8"
    }

    processResources {
        val props = mapOf(
            "version" to version,
            "minecraft_version" to "26.1.2",
            "neoforge_version_range" to "[26.1.2.0,26.2)",
        )
        inputs.properties(props)

        filesMatching("META-INF/neoforge.mods.toml") {
            expand(props)
        }
    }
}
