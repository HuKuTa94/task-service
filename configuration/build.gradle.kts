applyCommonProjectSetup()

plugins {
    applyCommonProjectPlugins()
    id(Plugins.Spring.boot) version Plugins.Spring.version
}

tasks.bootJar {
    archiveFileName.set("tasks.jar")
}

dependencies {
    // project
    // core
    api(project(":core:domain"))
    api(project(":core:application"))

    // api adapters
    api(project(":api:http"))

    // infrastructure adapters
    api(project(":infrastructure:persistence:postgresql"))

    // frameworks
    // spring
    implementation(platform(Libs.SpringBoot.bom))
    implementation(Libs.Liquibase.core)
    implementation(Libs.Spring.doc)
    implementation(Libs.SpringBoot.starter_web)
    implementation(Libs.SpringBoot.starter_jdbc)
}
