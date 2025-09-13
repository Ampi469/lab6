plugins {
    id("java")
    application
}

group = "itmo.programming"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":common"))
    implementation("com.google.code.gson:gson:2.10.1")
    implementation("org.apache.commons:commons-lang3:3.18.0")
    implementation("com.google.guava:guava:32.0.1-android")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

application {
    mainClass.set("itmo.programming.Main")
}

tasks.test {
    useJUnitPlatform()
}

tasks.jar {
    archiveBaseName.set("client")
    archiveVersion.set("")  // имя файла: client.jar
    destinationDirectory.set(layout.projectDirectory.dir("../jar")) // кладём в lab-5/jar
    manifest {
        attributes["Main-Class"] = "itmo.programming.Main"
    }
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from(configurations.runtimeClasspath.get().map { if (it.isDirectory) it else zipTree(it) })
}

tasks.withType<JavaCompile> {
    sourceCompatibility = "17"
    targetCompatibility = "17"
}

