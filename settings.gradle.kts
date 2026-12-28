pluginManagement {

    includeBuild("build-logic")

    repositories {
        gradlePluginPortal()
        mavenCentral()
        maven("https://maven.fabricmc.net/")
        maven("https://maven.limingzxc.top/repository/maven-public/")
    }

    val kv = file("version/version.txt").readText().trim()

    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == "org.jetbrains.kotlin.jvm") {
                useVersion(kv)
            }
        }
    }
}

rootProject.name = "fabric-language-kotlin"