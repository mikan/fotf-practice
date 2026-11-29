plugins {
    kotlin("jvm") version "2.4.20"
    application
}

group = "io.github.mikan"
version = "1.0-SNAPSHOT"

application {
    mainClass = "io.github.mikan.fotf.zettai.MainKt"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(platform("org.http4k:http4k-bom:6.61.0.0"))
    implementation("org.http4k:http4k-core")
    implementation("org.http4k:http4k-server-jetty")
    runtimeOnly("ch.qos.logback:logback-classic:1.6.8")
    testImplementation(kotlin("test"))
    testImplementation("io.strikt:strikt-core:0.34.0")
    testImplementation("org.http4k:http4k-client-jetty")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}
