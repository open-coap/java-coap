plugins {
    id("java-library")
}

description = "coap-metrics"

dependencies {
    api(project(":coap-core"))

    implementation("io.micrometer:micrometer-core:1.18.0")
    testImplementation("org.junit.jupiter:junit-jupiter-api:6.1.3")
    testImplementation(testFixtures(project(":coap-core")))
}
