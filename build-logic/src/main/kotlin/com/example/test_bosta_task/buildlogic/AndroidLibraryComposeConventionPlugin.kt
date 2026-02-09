package com.example.test_bosta_task.buildlogic

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidLibraryComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("org.jetbrains.kotlin.plugin.compose")

            extensions.configure<LibraryExtension> {
                buildFeatures {
                    compose = true
                }
            }

            val libs = libs()
            dependencies.add(
                "implementation",
                dependencies.platform(libs.findLibrary("androidx-compose-bom").get())
            )
            dependencies.add("implementation", libs.findLibrary("androidx-compose-ui").get())
            dependencies.add("implementation", libs.findLibrary("androidx-compose-animation").get())
            dependencies.add("implementation", libs.findLibrary("androidx-compose-ui-graphics").get())
            dependencies.add("implementation", libs.findLibrary("androidx-compose-ui-tooling-preview").get())
            dependencies.add("implementation", libs.findLibrary("androidx-compose-material3").get())
            dependencies.add(
                "androidTestImplementation",
                dependencies.platform(libs.findLibrary("androidx-compose-bom").get())
            )
            dependencies.add("debugImplementation", libs.findLibrary("androidx-compose-ui-tooling").get())
            dependencies.add("debugImplementation", libs.findLibrary("androidx-compose-ui-test-manifest").get())
        }
    }
}
