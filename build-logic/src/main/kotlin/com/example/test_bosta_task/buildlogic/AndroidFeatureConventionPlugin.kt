package com.example.test_bosta_task.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("testbosta.android.library")
            pluginManager.apply("testbosta.android.library.compose")
            pluginManager.apply("testbosta.android.hilt")

            val libs = libs()
            dependencies.add("implementation", libs.findLibrary("androidx-core-ktx").get())
            dependencies.add("implementation", libs.findLibrary("androidx-lifecycle-runtime-ktx").get())
            dependencies.add("implementation", libs.findLibrary("androidx-navigation-compose").get())
            dependencies.add("implementation", libs.findLibrary("androidx-lifecycle-viewmodel-compose").get())
            dependencies.add("implementation", libs.findLibrary("hilt-navigation-compose").get())
        }
    }
}
