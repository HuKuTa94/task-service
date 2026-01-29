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
    api(project(":infrastructure:orm:spring"))
    implementation(project(":infrastructure:orm:commons"))
//    implementation(project(":infrastructure:persistence:migrations"))

    // frameworks
    // spring
    implementation(platform(Libs.SpringBoot.bom))
    implementation(Libs.SpringBoot.starter_web)
    implementation(Libs.SpringBoot.starter_jdbc)
    implementation(Libs.SpringBoot.starter_data_jpa)
}
