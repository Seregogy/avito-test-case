plugins {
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
}

tasks.test {
	useJUnitPlatform()
}

/*
jooq {
	configurations {
		create("main") {
			jooqConfiguration.apply {
				logging = org.jooq.meta.jaxb.Logging.WARN

				jdbc.apply {
					driver = "org.postgresql.Driver"
					url = "jdbc:postgresql://localhost:5432/auto-loan-service"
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
						packageName = "com.financial.loan.persistence.model"
						directory = "src/main/java"
					}
				}
			}
		}
	}
}*/
