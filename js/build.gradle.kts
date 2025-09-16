repositories {
    mavenCentral()
}

plugins {
    alias(libs.plugins.kotlin.multiplatform.plugin)
    id("dev.opensavvy.vite.kotlin") version "0.6.3"

    distribution
}

kotlin {
    js {
//        TEST 1
        useEsModules()
        binaries.executable()
        browser {}
    }
    sourceSets {
        val jsMain by getting {
            dependencies {
//                implementation(project(":common"))
                implementation(libs.kotlinx.serializationJson)

                implementation(project.dependencies.enforcedPlatform(libs.kotlinWrappers.bom))
                implementation(libs.bundles.kotlinWrappers)
//                implementation(libs.kotlin.stdlibJs)

                /*
                JS/TS dependencies are not supported by libs.versions.toml. If you find a way, please add them to the build.gradle.toml
                and remove this comment.
                 */
                implementation(npm("react", libs.versions.react.get()))
                implementation(npm("react-dom", libs.versions.react.get()))
                implementation(npm("@vitejs/plugin-react", "5.0.2"))
            }
        }
    }
}

// TEST 2
vite {
    plugin("@vitejs/plugin-react", "react", "5.0.2")
    version.set("7.1.5")
    server {
        port = 3003
    }
}

// tasks.getByName("jsProcessResources") {
//    dependsOn(":typescript:npmRunViteBuild")
// }

project.plugins.withType<org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsPlugin> {
    project.the<org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsEnvSpec>().version = libs.versions.node
}
