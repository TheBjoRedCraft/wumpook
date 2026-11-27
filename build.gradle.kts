allprojects {
    version = findProperty("version") as String
    group = "dev.thebjoredcraft.wumpook"
}

plugins {
    id("com.gradleup.shadow") version "9.6.1"
}