plugins {
	java
	application
}

repositories {
	mavenCentral()
}

application {
	mainClass.set("unbosque.edu.co.App")
}

java {
	sourceCompatibility = JavaVersion.VERSION_17
	targetCompatibility = JavaVersion.VERSION_17
}

dependencies {
	compileOnly(libs.annotations)

	implementation(libs.drools.core)
	implementation(libs.drools.compiler)
	implementation(libs.drools.mvel)

	implementation(libs.slf4j.api)
	runtimeOnly(libs.slf4j.simple)

	testImplementation(platform(libs.junit.bom))
	testImplementation(libs.junit.jupiter)
}

tasks.test {
	useJUnitPlatform()
}

