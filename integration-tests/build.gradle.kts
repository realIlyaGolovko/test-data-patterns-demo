plugins {
    kotlin("jvm") version "1.9.25"
    id("io.qameta.allure") version "2.11.2"
}

group = "com.example"
version = "0.0.1-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-reflect:1.9.25")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.9.25")

    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-jackson:2.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.17.2")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.17.2")
    implementation("com.fasterxml.jackson.core:jackson-annotations:2.17.2")

    implementation("net.datafaker:datafaker:2.0.0")
    implementation("io.github.microutils:kotlin-logging-jvm:3.0.5")
    implementation("ch.qos.logback:logback-classic:1.4.14")

    implementation("org.junit.jupiter:junit-jupiter:5.10.0")
    implementation("org.assertj:assertj-core:3.24.2")
    implementation("io.kotest:kotest-assertions-core:5.5.5")

    implementation(platform("io.qameta.allure:allure-bom:2.24.0"))
    implementation("io.qameta.allure:allure-junit5")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

allure {
    version.set("2.24.0")
    adapter {
        autoconfigure.set(true)
        aspectjWeaver.set(true)
        frameworks {
            junit5 {
                enabled.set(true)
            }
        }
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
    systemProperties["allure.results.directory"] = layout.buildDirectory.dir("allure-results").get().asFile.absolutePath
}