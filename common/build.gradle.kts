version = rootProject.version

repositories {
    mavenCentral()
}

plugins {
    kotlin("multiplatform")
}

kotlin {
    jvm {
        withJava()
    }
    js {
        moduleName = "common-module"
        compilerOptions {
            target = "es2015"
        }
        generateTypeScriptDefinitions()
        binaries.library()
        nodejs()
    }
}
