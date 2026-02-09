plugins {
    id("testbosta.android.feature")
}

android {
    namespace = "com.example.test_bosta_task.feature.home"
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":core:domain"))
    implementation(project(":core:ui"))
    implementation(libs.androidx.compose.material.icons.extended)
}
