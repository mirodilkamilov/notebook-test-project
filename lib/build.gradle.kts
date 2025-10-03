plugins {
    kotlin("jvm")
}

dependencies {
    implementation(libs.bundles.kotlinxEcosystem)
    testImplementation("org.junit.jupiter:junit-jupiter:5.13.4")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}