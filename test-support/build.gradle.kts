import org.gradle.api.provider.ListProperty
import org.gradle.testing.jacoco.tasks.JacocoCoverageVerification

plugins {
    kotlin("jvm")
    `java-library`
    `maven-publish`
}

dependencies {
    api(libs.junit.jupiter)
    api(libs.assertj.core)
    api(libs.mockk)
    api(libs.jakarta.servlet.api)
    api(libs.jakarta.mail.angus)
    api(libs.playwright)
    api(libs.rest.assured)
    api(libs.spring.boot.autoconfigure)
    api(libs.spring.boot.test)
    api(libs.spring.boot.test.autoconfigure)
    api(libs.spring.boot.webmvc.test)
    api(libs.spring.test)
    api(libs.springdoc.openapi.starter.webmvc.api)

    // swagger-core maps the OpenAPI document with Jackson 2, which springdoc no longer passes on.
    implementation(libs.jackson.databind)

    testRuntimeOnly(libs.junit.platform.launcher)
}

// These system-test fixtures require real external infrastructure to execute: PlaywrightSystemTestBase
// launches a browser and StalwartMailClient opens an IMAP connection. Exclude them from coverage via
// the shared testing convention's exclusion list; pure helper classes stay covered by unit tests.
@Suppress("UNCHECKED_CAST")
(extensions.getByName("jacocoExclusionPatterns") as ListProperty<String>).addAll(
    "**/PlaywrightSystemTestBase*",
    "**/StalwartMailClient*",
)

afterEvaluate {
    tasks.named<JacocoCoverageVerification>("jacocoTestCoverageVerification") {
        violationRules {
            rule {
                limit {
                    counter = "LINE"
                    value = "COVEREDRATIO"
                    minimum = "1.00".toBigDecimal()
                }
            }
        }
    }
}
