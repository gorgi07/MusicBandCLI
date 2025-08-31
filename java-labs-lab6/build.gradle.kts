plugins {
    id("java")
    id("io.freefair.lombok") version "8.12"
}

group = "se.ifmo"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.fasterxml.jackson.core:jackson-databind:2.16.1")
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-csv:2.16.1")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.16.1")
    implementation("io.vertx:vertx-core:4.5.3")
    implementation("ch.qos.logback:logback-classic:1.5.18")
}


tasks.register<Jar>("client") {
    archiveClassifier.set("client")
    from(configurations.runtimeClasspath.get().filter { it.exists() }.map { if (it.isDirectory) it else zipTree(it) })
    manifest {
        attributes(
            mapOf(
                "Class-Path" to configurations.runtimeClasspath.get().files.joinToString(" ") { it.name },
                "Main-Class" to "se.ifmo.client.Main"
            )
        )
    }
    from(sourceSets.main.get().output) {
        exclude("se/ifmo/server/**")
    }
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

tasks.register<Jar>("server") {
    archiveClassifier.set("server")
    from(configurations.runtimeClasspath.get().filter { it.exists() }.map { if (it.isDirectory) it else zipTree(it) })
    manifest {
        attributes(
            mapOf(
                "Class-Path" to configurations.runtimeClasspath.get().files.joinToString(" ") { it.name },
                "Main-Class" to "se.ifmo.server.Main"
            )
        )
    }
    from(sourceSets.main.get().output) {
        exclude("se/ifmo/client/**")
    }
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}