import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
	val kotlinVersion = "2.0.21"

	id("org.springframework.boot") version "3.3.4"
	id("io.spring.dependency-management") version "1.1.6"
	kotlin("jvm") version "2.0.21"
	kotlin("plugin.spring") version "2.0.21"
	idea
}

group = "com.iron.kotlin"
version = "0.0.1-SNAPSHOT"
java.sourceCompatibility = JavaVersion.VERSION_25

object DependencyVersions {
	const val AWS_SDK_VERSION = "1.12.130"
	const val KOTLIN_LOGGING_VERSION = "2.1.16"
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-actuator")
	implementation("org.springframework.boot:spring-boot-starter-validation")
	implementation("org.springframework.boot:spring-boot-starter-webflux")

	// jackson
	implementation("com.fasterxml.jackson.module:jackson-module-kotlin")

	// kotlin
	implementation("org.jetbrains.kotlin:kotlin-reflect")
	implementation("org.jetbrains.kotlin:kotlin-stdlib")
	implementation("org.jetbrains.kotlinx:kotlinx-coroutines-reactor")
	implementation("io.projectreactor.kotlin:reactor-kotlin-extensions")

	// aws
	implementation(platform("com.amazonaws:aws-java-sdk-bom:${DependencyVersions.AWS_SDK_VERSION}"))
	implementation("com.amazonaws:aws-java-sdk-sts")
	implementation(platform("software.amazon.awssdk:bom:2.17.99"))
	implementation("software.amazon.awssdk:sts:2.17.99")

	// logging
	implementation("io.github.microutils:kotlin-logging:${DependencyVersions.KOTLIN_LOGGING_VERSION}")
	implementation("net.logstash.logback:logstash-logback-encoder:7.0.1")

	// db
	runtimeOnly("com.mysql:mysql-connector-j")

	implementation("io.springfox:springfox-boot-starter:3.0.0")
	implementation("io.springfox:springfox-swagger-ui:3.0.0")

	// test
	testImplementation("org.springframework.boot:spring-boot-starter-test") {
		exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
	}
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")

	testImplementation("org.mockito.kotlin:mockito-kotlin:4.0.0")
	testImplementation("org.mockito:mockito-inline:4.2.0")
}

idea {
	module {
		val kaptMain = file("build/generated/source/kapt/main")
		sourceDirs.add(kaptMain)
		generatedSourceDirs.add(kaptMain)
	}
}

springBoot.buildInfo { properties {  } }

configurations.all {
	resolutionStrategy.cacheChangingModulesFor(0, "seconds")
}

tasks.withType<KotlinCompile> {
	kotlinOptions {
		freeCompilerArgs = listOf("-Xjsr305=strict")
		jvmTarget = "21"
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
}

tasks.withType<Wrapper> {
	gradleVersion = "9.3.0"
}

defaultTasks("bootRun")
