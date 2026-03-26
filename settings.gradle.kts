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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "LoanHub"
include(":app")
include(":designkit")
include(":core")
include(":core:domain")
include(":core:data")
include(":feature")
include(":feature:loans_details")
include(":feature:loans")
include(":feature:my_loans")
include(":analytics")
include(":core:ui")
include(":feature:currency_exchange")
