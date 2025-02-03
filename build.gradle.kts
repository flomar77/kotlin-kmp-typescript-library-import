plugins {
    // These plugins are used in multiple subprojects
    alias(libs.plugins.kotlin.multiplatform.plugin) apply false
    alias(libs.plugins.kotlin.jvm.plugin) apply false
}

project.version = "1.0.0"
