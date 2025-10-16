plugins {
    kotlin("jvm") version ("2.2.0")
}
repositories {
    mavenCentral()
}
dependencies {
    implementation(kotlin("reflect"))
    implementation(libs.spring.beans)
    implementation(libs.spring.boot.web)
    testImplementation(libs.spring.boot.test)
}
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}
testing {
    suites {
        named<JvmTestSuite>("test"){
            useJUnitJupiter()
        }
    }
}