plugins {
	java
	id("org.springframework.boot") version "3.2.10"
	id("io.spring.dependency-management") version "1.1.6"
	id("org.liquibase.gradle") version "2.2.0" // Asegúrate de tener la versión correcta
}

group = "ucr.ac"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion.set(JavaLanguageVersion.of(21))
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
	implementation("io.github.cdimascio:java-dotenv:5.2.2")
	implementation("org.springframework.boot:spring-boot-starter-web")
	implementation("javax.annotation:javax.annotation-api:1.3.2")
	implementation("org.liquibase:liquibase-core")
	runtimeOnly("org.postgresql:postgresql")
	testImplementation ("org.springframework.boot:spring-boot-starter-test")


}



tasks.withType<Test> {
	useJUnitPlatform()
}
