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
    implementation("ch.qos.logback:logback-classic:1.5.13")
    implementation("org.slf4j:slf4j-api:2.0.9")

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
    archiveBaseName.set("server")
    archiveVersion.set("")// имя файла: server.jar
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

