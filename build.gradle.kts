plugins {
    alias(libs.plugins.iridium.extension)
}

tasks.jar {
    manifest {
        attributes(
            "Premain-Class" to "cc.asylum.iridium.reloading.agent.HotReloadingAgent",
            "Agent-Class" to "cc.asylum.iridium.reloading.agent.HotReloadingAgent",
            "Can-Redefine-Classes" to "true",
        )
    }
}

repositories {
    maven {
        url = uri("https://nexus.int.yyuh.de/repository/maven-public")
    }
    maven {
        url = uri("https://nexus.int.yyuh.de/repository/maven-snapshots")
    }
}

extensions.configure<org.gradle.api.publish.PublishingExtension> {
    repositories.clear()
    repositories {
        maven {
            name = "nexusDeploy"
            url = uri(
                if (version.toString().endsWith("-SNAPSHOT")) {
                    "https://nexus.int.yyuh.de/repository/maven-snapshots"
                } else {
                    "https://nexus.int.yyuh.de/repository/maven-releases"
                },
            )
            credentials(org.gradle.api.artifacts.repositories.PasswordCredentials::class.java) {
                username = providers.gradleProperty("nexusUsername").orNull
                password = providers.gradleProperty("nexusPassword").orNull
            }
        }
    }
}

tasks.withType(org.gradle.api.publish.maven.tasks.PublishToMavenRepository::class.java).configureEach {
    enabled = repository.name == "nexusDeploy"
}
