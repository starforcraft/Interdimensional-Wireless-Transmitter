plugins {
    id("com.refinedmods.refinedarchitect.neoforge")
}

repositories {
    maven {
        name = "Refined Storage"
        url = uri("https://maven.creeperhost.net")
        content {
            includeGroup("com.refinedmods.refinedstorage")
        }
    }
}

val modVersion = providers.gradleProperty("modVersion").get()

refinedarchitect {
    modId = "interdimensionalwirelesstransmitter"
    version = modVersion
    neoForge()
    dataGeneration(project(":common"))
    publishing {
        maven = true
    }
}

base {
    archivesName.set("interdimensionalwirelesstransmitter-neoforge")
}

val refinedstorageVersion = providers.gradleProperty("refinedstorageVersion").get()

val commonJava = configurations.named("commonJava")
val commonResources = configurations.named("commonResources")

dependencies {
    compileOnly(project(":common"))
    commonJava(project(path = ":common", configuration = "commonJava"))
    commonResources(project(path = ":common", configuration = "commonResources"))
    api("com.refinedmods.refinedstorage:refinedstorage-neoforge:${refinedstorageVersion}")
}
