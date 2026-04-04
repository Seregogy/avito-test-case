plugins {
	id("io.freefair.lombok") version "8.6"

	id("java")
}

group = "org.seregogy"
version = "unspecified"

repositories {
	mavenCentral()
}

dependencies {
	implementation(project(":domain"))
	implementation(project(":db"))

	testImplementation(platform(libs.junit.bom))
	testImplementation(libs.junit.jupiter)

	implementation(libs.jooq)
	implementation(libs.postgres.driver)

}

tasks.test {
	useJUnitPlatform()
}