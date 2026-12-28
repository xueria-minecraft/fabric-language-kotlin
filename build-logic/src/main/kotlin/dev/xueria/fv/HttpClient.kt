package dev.xueria.fv

import org.gradle.api.GradleException
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

internal val DefaultHttpClient = HttpTextClient()

internal class HttpTextClient(
    private val token: String? =
        System.getenv("GITHUB_TOKEN")
            .takeUnless { it.isNullOrBlank() },
) {
    companion object {
        const val TIMEOUT_MILLIS = 15_000
    }

    fun fetch(url: String): String {
        val uri = URL(url)
        val connection = uri.openConnection() as HttpURLConnection
        connection.requestMethod = "GET"
        connection.connectTimeout = TIMEOUT_MILLIS
        connection.readTimeout = TIMEOUT_MILLIS
        connection.setRequestProperty("Accept", "application/json, text/plain")
        connection.setRequestProperty("User-Agent", "Gradle Plugin")

        if (uri.host == "api.github.com" && token != null) {
            connection.setRequestProperty("Authorization", "Bearer $token")
        }

        try {
            val status = connection.responseCode
            if (status !in 200..299) {
                throw GradleException("GET $url failed with HTTP $status")
            }
            return connection.inputStream.bufferedReader().use { it.readText() }
        } catch (exception: IOException) {
            throw GradleException("GET $url failed: ${exception.message}", exception)
        } finally {
            connection.disconnect()
        }
    }
}