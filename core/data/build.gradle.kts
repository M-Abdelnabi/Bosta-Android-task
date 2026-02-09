plugins {
    id("testbosta.android.library")
    id("testbosta.android.hilt")
    id("testbosta.android.testing")
}

android {
    namespace = "com.example.test_bosta_task.core.data"
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":core:domain"))
    implementation(project(":core:database"))
    implementation(project(":core:network"))

    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.retrofit.core)
    testImplementation(libs.kotlinx.coroutines.test)
}
