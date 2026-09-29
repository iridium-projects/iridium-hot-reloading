plugins {
    alias(libs.plugins.iridium.conventions)
}

dependencies {
    api(libs.iridium.core)
    api(libs.iridium.log)
    implementation(libs.iridium.web)
    compileOnly(libs.iridium.codegen)
    annotationProcessor(libs.iridium.codegen)
    annotationProcessor(libs.iridium.core)
    annotationProcessor(libs.iridium.web)
    annotationProcessor(libs.iridium.config)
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
