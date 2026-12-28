package dev.xueria.fv

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.register

class FetchVersion : Plugin<Project> {

    override fun apply(project: Project) {
        project.tasks.register<FetchVersionTask>("fetchVersion") {
            group = "release"
            description = "fetch kotlin and library versions from upstream"

            releaseTag.convention(
                project.providers.gradleProperty("releaseTag")
                    .orElse(project.providers.of(LatestTagValueSource::class.java) {})
            )
            versionFile.set(project.layout.projectDirectory.file("version/version.txt"))
            libraryFile.set(project.layout.projectDirectory.file("version/library.json"))
            tagFile.set(project.layout.projectDirectory.file("version/tag.txt"))
        }
    }

}
