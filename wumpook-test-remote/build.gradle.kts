plugins {
    kotlin("jvm") version "2.4.10"
    id("com.gradleup.shadow") version "9.6.1"
}


repositories {
    mavenCentral()
    maven("https://jitpack.io/")
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation("com.github.thebjoredcraft.wumpook:wumpook-api:v1.0.0")
    implementation("ch.qos.logback:logback-classic:1.5.38")
}

kotlin {
    jvmToolchain(25)
}
