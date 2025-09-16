version = rootProject.version

repositories {
    mavenCentral()
}

plugins {
    kotlin("multiplatform")
}

kotlin {
    js {
        version = "0.0.1"
        outputModuleName = "common-module"
        compilerOptions {
            target = "es2015"
        }
        generateTypeScriptDefinitions()
        binaries.library()
        nodejs()
    }
//    js(IR) {
//        browser()
//    }
}
