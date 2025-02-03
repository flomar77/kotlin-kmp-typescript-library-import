import org.jetbrains.kotlin.gradle.targets.js.webpack.KotlinWebpackConfig

repositories {
    mavenCentral()
}

plugins {
    alias(libs.plugins.kotlin.multiplatform.plugin)
    alias(libs.plugins.kfc.latestWebpack.plugin)

    distribution
}

kotlin {
    js {
        binaries.executable()
        browser {
            // See further webpack config in all files in the directory /webpack.config.d
            commonWebpackConfig {
                outputFileName = "main.js"
                showProgress = false
                mode = KotlinWebpackConfig.Mode.DEVELOPMENT
            }

            webpackTask {}
            testTask {}
        }
    }
    sourceSets {
        val jsMain by getting {
            dependencies {
                implementation(project(":common"))
                implementation(libs.kotlinx.serializationJson)

                implementation(project.dependencies.enforcedPlatform(libs.kotlinWrappers.bom))
                implementation(libs.bundles.kotlinWrappers)
            }
        }
    }
}

tasks.getByName("jsProcessResources") {
    dependsOn(":typescript:npmRunViteBuild")
}

project.plugins.withType<org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsPlugin> {
    project.the<org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsEnvSpec>().version = libs.versions.node
}
