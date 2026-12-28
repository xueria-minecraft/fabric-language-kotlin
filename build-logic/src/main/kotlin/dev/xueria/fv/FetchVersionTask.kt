package dev.xueria.fv

import dev.xueria.fv.FetchVersionConstants.KOTLIN_LIBRARY_PATH
import dev.xueria.fv.FetchVersionConstants.KOTLIN_VERSION_PATH
import dev.xueria.fv.FetchVersionConstants.UPSTREAM_BASE_URL
import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction
import java.io.File

abstract class FetchVersionTask : DefaultTask() {

    @get:Input
    @get:Optional
    abstract val releaseTag: Property<String>

    @get:OutputFile
    abstract val versionFile: RegularFileProperty

    @get:OutputFile
    abstract val libraryFile: RegularFileProperty

    @get:OutputFile
    abstract val tagFile: RegularFileProperty

    @TaskAction
    fun fetch() {
        val tag = releaseTag.get().trim()

        if (tag.isBlank()) {
            throw GradleException("release tag can't be blank")
        }

        val versionOutput = versionFile.get().asFile
        val libraryOutput = libraryFile.get().asFile
        val tagOutput = tagFile.get().asFile

        val previousTag = tagOutput
            .takeIf { it.isFile }
            ?.readText()
            ?.trim()
            ?.takeIf { it.isNotEmpty() }

        if (tag == previousTag && versionOutput.isFile && libraryOutput.isFile) {
            logger.lifecycle("upstream version unchanged ($tag), skipping update")
            return
        }

        logger.lifecycle("updating upstream version: ${previousTag ?: "<none>"} -> $tag")

        val base = "$UPSTREAM_BASE_URL/$tag"

        val versionText = DefaultHttpClient.fetch("$base/$KOTLIN_VERSION_PATH").trim()
        val libraryText = DefaultHttpClient.fetch("$base/$KOTLIN_LIBRARY_PATH").trim()

        versionOutput.tryWriteText(versionText)
        libraryOutput.tryWriteText(libraryText)
        tagOutput.tryWriteText(tag)
    }

    private fun File.tryWriteText(text: String) {
        parentFile?.mkdirs()
        writeText(text)
    }
}
