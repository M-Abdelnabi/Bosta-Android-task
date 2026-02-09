plugins {
    id("testbosta.android.library")
    id("testbosta.android.hilt")
    id("testbosta.android.room")
    id("testbosta.android.testing")
}

android {
    namespace = "com.example.test_bosta_task.core.database"
}

dependencies {
    implementation(libs.gson)

    androidTestImplementation(libs.kotlinx.coroutines.test)
}
