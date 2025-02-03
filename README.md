# Kotlin Multiplatform example setup 

Kotlin Multiplatform example setup with 3 packages: Kotlin/JS-package, Typescript-package ("my-library") and a common-package used by both.

Note that "my-library" depends on the common-distribution-build (see "buildCommonDist" in gradle task `:typescript:npmRunViteBuild` in typescript/build.gradle.kts)

Note that the js-package depends on the typescript-distribution-build (see in gradle task `:js:jsProcessResources` in js/build.gradle.kts). 

In order to add "my-library" as js-dependency we add it programmatically in the root package.json workspaces (see `JsBuildUtils.addComponentsLibraryToWorkspaces()` method in typescript/build.gradle.kts), 
as discussed in [kotlin-slack](https://kotlinlang.slack.com/archives/C0B8L3U69/p1736504037539559?thread_ts=1736247633.554919&cid=C0B8L3U69).

# How to run (Start Kotlin/JS)
 
Run `./gradlew js:jsBrowserDevelopmentRun`
