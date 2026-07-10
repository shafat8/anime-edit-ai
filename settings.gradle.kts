pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "AnimeEditAI"

include(
    ":app",
    ":core",
    ":storage",
    ":audio-analysis",
    ":video-analysis",
    ":style-interpreter",
    ":decision-engine",
    ":timeline-engine",
    ":effects-engine",
    ":export-engine"
)
