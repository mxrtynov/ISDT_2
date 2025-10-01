plugins {
    id("java")
    id("application")
}

group = "org.example"
version = "1.0.0"

java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.microsoft.sqlserver:mssql-jdbc:13.2.0.jre11")
    implementation("commons-configuration:commons-configuration:1.10")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

application {
    mainClass = "org.example.app.Main"
    applicationDefaultJvmArgs = listOf(
        "--enable-native-access=ALL-UNNAMED",
        "--add-opens=java.base/java.lang=ALL-UNNAMED"
    )
}

tasks.test {
    useJUnitPlatform()
}

tasks.jar {
    manifest {
        attributes(
            "Main-Class" to "org.example.app.Main"
        )
    }
    from(configurations.runtimeClasspath.get().map { if (it.isDirectory) it else zipTree(it) })
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

tasks.register("hello") {
    doLast {
        println("Hello, Music Collection Gradle Project!")
    }
}

tasks.register("copyJar", Copy::class) {
    from(tasks.jar)
    into("release")
}

tasks.register("showDependencies") {
    doLast {
        println("Dependencies:")
        configurations.implementation.get().allDependencies.forEach { dep ->
            println("   - ${dep.group}:${dep.name}:${dep.version}")
        }
    }
}

tasks.register("projectInfo") {
    doLast {
        println("Project Info:")
        println("   Name: ${project.name}")
        println("   Version: ${project.version}")
        println("   Main class: ${application.mainClass.get()}")
    }
}

tasks.register("createRelease") {
    doLast {
        println("Creating release version...")
    }
    dependsOn("clean", "build", "copyJar")
}

tasks.named("copyJar") {
    dependsOn(tasks.build)
}