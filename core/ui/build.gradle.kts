plugins {
    id("testbosta.android.library")
    id("testbosta.android.library.compose")
    id("testbosta.android.testing")
}

android {
    namespace = "com.example.test_bosta_task.core.ui"
}

dependencies {
    implementation(libs.coil.compose)
}
