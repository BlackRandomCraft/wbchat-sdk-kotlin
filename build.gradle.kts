plugins {
    kotlin("jvm") version "2.2.20"
    kotlin("plugin.serialization") version "2.2.20"
    `maven-publish`
}

group = "ru.blackrandcrf.wb.chat"
version = "0.1.0"

repositories {
    mavenCentral()
}

val ktorVersion = "3.0.3"
val coroutinesVersion = "1.10.1"
val serializationVersion = "1.8.0"

dependencies {
    api("io.ktor:ktor-client-core:$ktorVersion")
    api("io.ktor:ktor-client-cio:$ktorVersion")
    api("io.ktor:ktor-client-content-negotiation:$ktorVersion")
    api("io.ktor:ktor-serialization-kotlinx-json:$ktorVersion")
    api("org.jetbrains.kotlinx:kotlinx-coroutines-core:$coroutinesVersion")
    api("org.jetbrains.kotlinx:kotlinx-serialization-json:$serializationVersion")

    testImplementation(kotlin("test"))
    testImplementation("io.ktor:ktor-client-mock:$ktorVersion")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:$coroutinesVersion")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
    withSourcesJar()
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

tasks.test {
    useJUnitPlatform()
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            artifactId = "wbchat-sdk-kotlin"
        }
    }
    repositories {
        maven {
            name = "reposilite"
            val isSnapshot = version.toString().endsWith("-SNAPSHOT")
            url = uri(
                if (isSnapshot) {
                    "https://repo.blackrandcrf.ru/snapshots"
                } else {
                    "https://repo.blackrandcrf.ru/releases"
                }
            )
            credentials {
                username = providers.gradleProperty("reposiliteUsername")
                    .orElse(providers.environmentVariable("REPOSILITE_USERNAME"))
                    .orNull
                password = providers.gradleProperty("reposilitePassword")
                    .orElse(providers.environmentVariable("REPOSILITE_PASSWORD"))
                    .orNull
            }
        }
    }
}
