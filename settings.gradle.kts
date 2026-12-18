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

rootProject.name = "ContentControlCenter"

// Core Modules
include(":app")
include(":core")
include(":core-ui")
include(":core-domain")
include(":core-data")
include(":core-database")

// Feature Modules
include(":feature-projects")
include(":feature-tasks")
include(":feature-calendar")
include(":feature-finance")
include(":feature-notes")
include(":feature-contacts")
include(":feature-goals")
include(":feature-files")
include(":feature-backup")
include(":feature-notifications")
include(":feature-settings")
include(":feature-security")
include(":feature-custom-db")
include(":feature-documents")
include(":feature-reports")
