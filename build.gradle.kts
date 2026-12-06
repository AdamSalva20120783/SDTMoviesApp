plugins {
    kotlin("jvm") version "2.4.21"
    kotlin("plugin.serialization") version "2.4.21"
    // KDoc generation plugin
    id("org.jetbrains.dokka") version "2.2.0"
    jacoco
    id("org.jlleitschuh.gradle.ktlint") version "14.0.1"
    application
}

group = "ie.setu"
version = "3.0-Release"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    // Source: https://mvnrepository.com/artifact/io.github.oshai/kotlin-logging-jvm
    implementation("io.github.oshai:kotlin-logging-jvm:8.0.4")
    // Source: https://mvnrepository.com/artifact/org.slf4j/slf4j-simple
    implementation("org.slf4j:slf4j-simple:2.0.20")
    implementation("tools.jackson.core:jackson-databind:3.1.8")
    implementation("tools.jackson.module:jackson-module-kotlin:3.1.4")
    implementation("tools.jackson.dataformat:jackson-dataformat-xml:3.1.4")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.12.0")
    implementation("org.jetbrains.dokka:dokka-gradle-plugin:2.2.0")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}

ktlint {
    version.set("1.8.0")
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = "MainKt"
    }
}
