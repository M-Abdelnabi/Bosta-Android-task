plugins {
    `kotlin-dsl`
}

group = "com.example.test_bosta_task.buildlogic"

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(libs.android.gradle.plugin)
    implementation(libs.kotlin.gradle.plugin)
    implementation(libs.hilt.gradle.plugin)
    implementation(libs.ksp.gradle.plugin)
}

gradlePlugin {
    plugins {
        register("androidApplicationConvention") {
            id = "testbosta.android.application"
            implementationClass = "com.example.test_bosta_task.buildlogic.AndroidApplicationConventionPlugin"
        }
        register("androidApplicationComposeConvention") {
            id = "testbosta.android.application.compose"
            implementationClass = "com.example.test_bosta_task.buildlogic.AndroidApplicationComposeConventionPlugin"
        }
        register("androidLibraryConvention") {
            id = "testbosta.android.library"
            implementationClass = "com.example.test_bosta_task.buildlogic.AndroidLibraryConventionPlugin"
        }
        register("androidLibraryComposeConvention") {
            id = "testbosta.android.library.compose"
            implementationClass = "com.example.test_bosta_task.buildlogic.AndroidLibraryComposeConventionPlugin"
        }
        register("androidHiltConvention") {
            id = "testbosta.android.hilt"
            implementationClass = "com.example.test_bosta_task.buildlogic.AndroidHiltConventionPlugin"
        }
        register("androidRoomConvention") {
            id = "testbosta.android.room"
            implementationClass = "com.example.test_bosta_task.buildlogic.AndroidRoomConventionPlugin"
        }
        register("androidFeatureConvention") {
            id = "testbosta.android.feature"
            implementationClass = "com.example.test_bosta_task.buildlogic.AndroidFeatureConventionPlugin"
        }
        register("jvmLibraryConvention") {
            id = "testbosta.jvm.library"
            implementationClass = "com.example.test_bosta_task.buildlogic.JvmLibraryConventionPlugin"
        }
        register("androidTestingConvention") {
            id = "testbosta.android.testing"
            implementationClass = "com.example.test_bosta_task.buildlogic.AndroidTestingConventionPlugin"
        }
    }
}
