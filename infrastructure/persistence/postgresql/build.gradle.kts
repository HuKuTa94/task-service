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
    testImplementation(testFixtures(project(":core:application")))
    testFixturesImplementation(testFixtures(project(":core:application")))

    // frameworks
    implementation(platform(Libs.SpringBoot.bom))
    implementation(Libs.Liquibase.core)
    implementation(Libs.Postgresql.postgresql)
    implementation(Libs.SpringBoot.starter)
    implementation(Libs.SpringBoot.starter_jdbc)

    testImplementation(platform(Libs.SpringBoot.bom))
    testImplementation(Libs.Liquibase.core)
    testImplementation(Libs.SpringBoot.starter_test)
    testImplementation(Libs.TestContainers.postgresql)

    testImplementation(platform("io.kotest:kotest-bom:6.0.3"))
    testImplementation("io.kotest:kotest-runner-junit5")
    testImplementation("io.kotest:kotest-assertions-core")
    testImplementation("io.kotest:kotest-extensions-spring")

    testFixturesImplementation(platform(Libs.SpringBoot.bom))
    testFixturesImplementation(Libs.Liquibase.core)
    testFixturesImplementation(Libs.SpringBoot.starter_jdbc)
    testFixturesImplementation(Libs.TestContainers.postgresql)
}
