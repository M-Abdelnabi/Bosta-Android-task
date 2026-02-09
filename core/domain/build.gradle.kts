plugins {
    id("testbosta.jvm.library")
}

dependencies {
    implementation(project(":core:model"))
    implementation(libs.javax.inject)
    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
}
