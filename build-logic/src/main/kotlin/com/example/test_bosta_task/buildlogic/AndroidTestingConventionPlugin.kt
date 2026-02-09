package com.example.test_bosta_task.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidTestingConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            val libs = libs()
            dependencies.add("testImplementation", libs.findLibrary("junit").get())
            dependencies.add("androidTestImplementation", libs.findLibrary("androidx-junit").get())
            dependencies.add("androidTestImplementation", libs.findLibrary("androidx-espresso-core").get())
        }
    }
}
