package dev.xueria.fv

object FetchVersionConstants {
    const val UPSTREAM_BASE_URL =
        "https://raw.githubusercontent.com/FabricMC/fabric-language-kotlin"

    const val LATEST_RELEASES_URL = "https://api.github.com/repos/FabricMC/fabric-language-kotlin/releases/latest"

    const val KOTLIN_VERSION_PATH = "generated/kotlin_version.txt"
    const val KOTLIN_LIBRARY_PATH = "generated/library_versions.json"
}