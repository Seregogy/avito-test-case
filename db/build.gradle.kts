plugins {
	id("nu.studer.jooq") version "10.2.1"
	id("java")
}

group = "org.seregogy"
version = "unspecified"

repositories {
	mavenCentral()
}

dependencies {
	testImplementation(platform(libs.junit.bom))
	testImplementation(libs.junit.jupiter)

	implementation(libs.postgres.driver)
	jooqGenerator(libs.postgres.driver)
}

tasks.test {
	useJUnitPlatform()
}

jooq {
	configurations {
		create("main") {
			jooqConfiguration.apply {
				logging = org.jooq.meta.jaxb.Logging.WARN

				jdbc.apply {
					driver = "org.postgresql.Driver"
					url = "jdbc:postgresql://localhost:5432/avito-test-case"
					user = "postgres"
				}

				generator.apply {
					database.apply {
						name = "org.jooq.meta.postgres.PostgresDatabase"
						inputSchema = "public"
					}

					generate.apply {
						isDeprecated = false
						isRecords = true
						isFluentSetters = true
					}

					target.apply {
						packageName = "org.seregogy.model"
						directory = "src/main/java/generated"
					}
				}
			}
		}
	}
}

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}