package dev.xueria.fv

import dev.xueria.fv.FetchVersionConstants.LATEST_RELEASES_URL
import org.gradle.api.GradleException
import org.gradle.api.provider.ValueSource
import org.gradle.api.provider.ValueSourceParameters

abstract class LatestTagValueSource : ValueSource<String, ValueSourceParameters.None> {

    companion object {
        // language=regexp
        const val TagRegex = "\"tag_name\"\\s*:\\s*\"([^\"]+)\""
    }

    override fun obtain(): String {
        val json = DefaultHttpClient.fetch(LATEST_RELEASES_URL)
        return Regex(TagRegex).find(json)?.groupValues?.get(1)
            ?: throw GradleException("cannot resolve latest upstream release tag")
    }
}