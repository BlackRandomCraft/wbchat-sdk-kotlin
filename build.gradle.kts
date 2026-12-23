plugins {
    kotlin("jvm") version "2.2.20"
    kotlin("plugin.serialization") version "2.2.20"
    `maven-publish`
}

group = "ru.blackrandcrf.wb.chat"
version = resolveProjectVersion()

fun resolveProjectVersion(): String {
    val explicit = providers.gradleProperty("version")
        .orElse(providers.environmentVariable("PROJECT_VERSION"))
        .orNull
        ?.trim()
        ?.takeIf { it.isNotEmpty() && it != "unspecified" }
    if (explicit != null) {
        return if (explicit.length > 1 && explicit.startsWith("v") && explicit[1].isDigit()) {
            explicit.substring(1)
        } else {
            explicit
        }
    }

    val described = runCatching {
        val output = providers.exec {
            commandLine("git", "describe", "--tags", "--long", "--match", "v[0-9]*", "--abbrev=7")
            isIgnoreExitValue = true
        }
        if (output.result.get().exitValue == 0) {
            output.standardOutput.asText.get().trim()
        } else {
            null
        }
    }.getOrNull()

    if (described.isNullOrEmpty()) {
        return "0.1.0-SNAPSHOT"
    }

    val match = Regex("""^v(\d+)\.(\d+)\.(\d+)(?:-([0-9A-Za-z.-]+))?-(\d+)-g[0-9a-f]+$""")
        .matchEntire(described)
        ?: return "0.1.0-SNAPSHOT"

    val major = match.groupValues[1].toInt()
    val minor = match.groupValues[2].toInt()
    val patch = match.groupValues[3].toInt()
    val preRelease = match.groupValues[4].takeIf { it.isNotEmpty() }
    val commitsSinceTag = match.groupValues[5].toInt()

    return when {
        commitsSinceTag == 0 -> {
            if (preRelease != null) "$major.$minor.$patch-$preRelease" else "$major.$minor.$patch"
        }
        preRelease != null -> "$major.$minor.$patch-SNAPSHOT"
        else -> "$major.$minor.${patch + 1}-SNAPSHOT"
    }
}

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

tasks.jar {
    manifest {
        attributes(
            "Implementation-Title" to project.name,
            "Implementation-Version" to project.version.toString(),
        )
    }
}

val resolvedVersion = version.toString()
tasks.register("printVersion") {
    group = "help"
    description = "Prints the resolved project version."
    doLast {
        println(resolvedVersion)
    }
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            artifactId = "wbchat-sdk-kotlin"
            pom {
                name.set("wbchat-sdk-kotlin")
                description.set("Unofficial Kotlin SDK for WB Chat Bot HTTP API")
                url.set("https://github.com/BlackRandomCraft/wbchat-sdk-kotlin")
                licenses {
                    license {
                        name.set("MIT License")
                        url.set("https://opensource.org/licenses/MIT")
                    }
                }
                scm {
                    url.set("https://github.com/BlackRandomCraft/wbchat-sdk-kotlin")
                    connection.set("scm:git:git://github.com/BlackRandomCraft/wbchat-sdk-kotlin.git")
                    developerConnection.set("scm:git:ssh://git@github.com/BlackRandomCraft/wbchat-sdk-kotlin.git")
                }
            }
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
