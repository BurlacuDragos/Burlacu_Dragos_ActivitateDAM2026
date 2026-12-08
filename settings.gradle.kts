pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "DRAGOS SEMINAR22"
include(":app")
include(":app:modulul2")
include(":app:modulul3")
include(":app:modulul4")
include(":app:modulul5")
include(":app:modulul6")
include(":app:modulul7")
include(":app:modulul8")
include(":app:modulul9")
