plugins {
    id("io.freefair.lombok") version "8.6"

    id("org.springframework.boot") version "3.2.0"
    id("io.spring.dependency-management") version "1.1.4"
    id("java")
}

group = "org.seregogy"
version = "1.0-SNAPSHOT"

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