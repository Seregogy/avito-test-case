plugins {
    id("io.freefair.lombok") version "8.6"
    application

    id("org.springframework.boot") version "3.2.0"
    id("io.spring.dependency-management") version "1.1.4"
    id("java")
    id("com.gradleup.shadow") version "8.3.5"
}

group = "org.seregogy"
version = "1.0-SNAPSHOT"

application {
    mainClass.set("org.seregogy.Main")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":domain"))
    implementation(project(":data"))

    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform)

    implementation(libs.jooq)

    implementation(libs.postgres.driver)

    implementation(libs.spring.boot.starter.web)
    implementation(libs.spring.boot.security)
    implementation(libs.spring.boot.starter.jooq)
    implementation(libs.spring.boot.validation)

    implementation(libs.jjwt.api)
    implementation(libs.jjwt.impl)
    implementation(libs.jjwt.jackson)
}

tasks.test {
    useJUnitPlatform()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = application.mainClass.get()
    }
}
