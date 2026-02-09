plugins {
    id("testbosta.android.library")
    id("testbosta.android.hilt")
    id("testbosta.android.testing")
}

android {
    namespace = "com.example.test_bosta_task.core.network"

    defaultConfig {
        buildConfigField("String", "RAWG_API_KEY", "\"${getApiKey()}\"")
        buildConfigField("String", "BASE_URL", "\"https://api.rawg.io/api/\"")
    }

    buildFeatures {
        buildConfig = true
    }
}

fun Project.getApiKey(): String {
    val localFile = rootProject.file("local.properties")
    return if (localFile.exists()) {
        localFile.readLines()
            .find { it.startsWith("rawg_api_key=") }
            ?.substringAfter("rawg_api_key=")
            ?: ""
    } else ""
}

dependencies {
    implementation(libs.retrofit.core)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp.core)
    implementation(libs.okhttp.logging.interceptor)
    testImplementation(libs.kotlinx.coroutines.test)
}
