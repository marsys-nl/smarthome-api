import org.jetbrains.kotlin.gradle.dsl.JvmDefaultMode

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.maven.publish)
    alias(libs.plugins.test.balloon)
}

group = "network.marsys.smarthome"
version = libs.versions.smarthome.api.get()

kotlin {
    jvmToolchain(libs.versions.jvm.toolchain.get().toInt())

    applyDefaultHierarchyTemplate()

    jvm {
        compilerOptions {
            jvmDefault.set(JvmDefaultMode.NO_COMPATIBILITY)
        }
    }

    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.smarthome.domain)
        }

        commonTest.dependencies {
            implementation(libs.kotlin.expect.core)
            implementation(libs.test.balloon.core)
        }
    }
}

mavenPublishing {
    publishToMavenCentral()
    signAllPublications()

    coordinates(
        groupId = "network.marsys.smarthome",
        artifactId = "smarthome-api",
        version = libs.versions.smarthome.api.get(),
    )

    pom {
        name.set("SmartHome - API")
        description.set("API models for SmartHome system, used by both the app and the hub in order to communicate")
        inceptionYear.set("2025")
        url.set("https://github.com/marsys-nl/smarthome-api")

        organization {
            name.set("Marsys")
            url.set("https://www.marsys.network")
        }

        developers {
            developer {
                id.set("nmrsmn")
                name.set("Niels Marsman")
                email.set("niels.marsman@gmail.com")
            }
        }

        scm {
            url.set("https://github.com/marsys-nl/smarthome-api")
            connection.set("git@github.com:marsys-nl/smarthome-api.git")
        }

        licenses {
            license {
                name = "The MIT License (MIT)"
                url = "https://mit-license.org/"
                distribution = "https://mit-license.org/"
            }
        }
    }
}
