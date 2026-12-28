plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
    gradlePluginPortal()
}

gradlePlugin {
    plugins {
        create("fetchVersion") {
            id = "dev.xueria.fetch-version"
            implementationClass = "dev.xueria.fv.FetchVersion"
        }
    }
}