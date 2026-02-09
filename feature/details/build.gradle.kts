plugins {
    id("testbosta.android.feature")
    id("testbosta.android.testing")
}

android {
    namespace = "com.example.test_bosta_task.feature.details"
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":core:domain"))
    implementation(project(":core:ui"))
    implementation(libs.coil.compose)
    implementation(libs.androidx.compose.material.icons.extended)
    testImplementation(libs.kotlinx.coroutines.test)
}
