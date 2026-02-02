applyCommonProjectSetup()

plugins {
    applyCommonProjectPlugins()
}

dependencies {
    // project
    implementation(project(":core:domain"))
    implementation(project(":core:application"))
    testImplementation(testFixtures(project(":core:domain")))
    testFixturesImplementation(testFixtures(project(":core:domain")))

    // frameworks
    implementation(platform(Libs.SpringBoot.bom))
    implementation(Libs.SpringBoot.starter_web)
    implementation(Libs.Swagger.models)
    implementation(Libs.Swagger.annotations)

    testImplementation(Libs.Mockk.mockk)
    testImplementation(Libs.SpringBoot.starter_test)
    testImplementation(Libs.Jackson.module_kotlin)
}