import com.github.gradle.node.npm.task.NpmTask
import com.google.gson.Gson
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import java.nio.file.Files
import java.nio.file.Paths
import kotlin.random.Random

plugins {
    alias(libs.plugins.nodeGradle.node.plugin)
}
node {
    version = libs.versions.node
    npmVersion = libs.versions.npm
    download = true
    npmWorkDir = file("${project.projectDir}/.gradle/npm")
    workDir = file("${project.projectDir}/.gradle/node")
    nodeProjectDir = file("${project.projectDir}/my-library")
}

val npmInstallTask: Task = project(":typescript").tasks["npmInstall"]
// val buildCommonDist: Task = project(":common").tasks["jsNodeProductionLibraryDistribution"]

tasks.getByName("npmInstall") {
    outputs.upToDateWhen { false }
//    mustRunAfter(buildCommonDist)
}

val npmRunViteBuild =
    tasks.register<NpmTask>("npmRunViteBuild") {
//        dependsOn(buildCommonDist)
        dependsOn(npmInstallTask)
        args.set(listOf("run", "build"))
        doFirst { project.logger.lifecycle("# TYPESCRIPT: MY-LIBRARY DISTRIBUTION BUILD STARTED") }
        doLast {
            LibraryPackageJson().create()
            project.logger.lifecycle("# TYPESCRIPT: MY-LIBRARY DISTRIBUTION BUILD FINISHED")
        }
    }
/*
* Link the my-library to kotlin Js via root package.json
* Build js without caching
*/
rootProject.rootProject.plugins.withType<org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsRootPlugin> {
    rootProject.rootProject.tasks.named("kotlinNpmInstall").configure {
//        mustRunAfter(":typescript:npmRunViteBuild")
        outputs.upToDateWhen { false }
    }
    rootProject.rootProject.tasks.named("kotlinYarnSetup").configure {
        outputs.upToDateWhen { false }
    }
    rootProject.rootProject.tasks.named("kotlinStoreYarnLock").configure {
        dependsOn("kotlinUpgradeYarnLock")
        outputs.upToDateWhen { false }
    }
    rootProject.rootProject.tasks.named("kotlinUpgradeYarnLock").configure {
        outputs.upToDateWhen { false }
    }
    rootProject.rootProject.tasks.named("rootPackageJson").configure {
        outputs.upToDateWhen { false }
//        doLast {
//            JsBuildUtils().addComponentsLibraryToWorkspaces()
//        }
    }
}

internal class JsBuildUtils {
    fun coreJsDistributionExists(): Boolean {
        val exist = project.rootDir.resolve("core/build/dist/js/productionLibrary").exists()
        println("coreJsDistributionExists: $exist")
        return exist
    }

    fun addComponentsLibraryToWorkspaces() {
        val packageJsonFile =
            project.rootProject.layout.buildDirectory
                .file("./js/package.json")
                .get()
                .asFile
        if (packageJsonFile.exists()) {
            val jsonString = overrideJsonFrom(packageJsonFile)
            packageJsonFile.writeText(jsonString)
            project.logger.lifecycle("# package.json '${packageJsonFile.absolutePath}' has been successfully updated.")
        }
    }

    @Suppress("UNCHECKED_CAST")
    private fun overrideJsonFrom(packageJsonFile: File): String {
        val slurper = JsonSlurper()
        val parsedJson = slurper.parseText(packageJsonFile.readText()) as Map<*, *>
        val workspaces = parsedJson["workspaces"] as MutableList<String>
        workspaces.add("../../typescript/my-library/dist")
        val modifiedJson =
            parsedJson.toMutableMap().apply {
                this["workspaces"] = workspaces
            }
        return JsonOutput.prettyPrint(JsonOutput.toJson(modifiedJson))
    }
}

interface InjectedExecOps {
    @get:Inject val execOps: ExecOperations
}

internal class LibraryPackageJson {
    private val injected = project.objects.newInstance<InjectedExecOps>()

    private fun randomVersion(): String = Random.nextInt(0, 100).toString()

    private fun packageJsonData(version: String): Map<String, Any> =
        mapOf(
            "name" to "my-library",
            "author" to "Me",
            "private" to true,
            "version" to version,
            "type" to "module",
            "main" to "main.js",
            "types" to "./lib/main.d.ts",
        )

    fun create() {
        val version = "0.0.${randomVersion()}"
        val data = packageJsonData(version)
        val json = Gson().toJson(data)
        val outputPath = Paths.get(layout.projectDirectory.toString(), "my-library/dist", "package.json")
        Files.createDirectories(outputPath.parent) // if not there
        Files.write(outputPath, json.toByteArray())
        println("# package.json file with version \"$version\" created in \"$outputPath\"")
    }
}
