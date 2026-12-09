package network.marsys.smarthome.api.models.entity

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.api.expectThrows
import dev.nmarsman.expect.assertions.isA
import dev.nmarsman.expect.assertions.isEqualTo
import dev.nmarsman.expect.assertions.isNotNull
import dev.nmarsman.expect.assertions.isNull
import kotlinx.serialization.json.Json
import network.marsys.smarthome.api.apiModuleSerializersModule
import network.marsys.smarthome.api.helper.controllable

val LightEntityResponseSnapshotTest by testSuite(
    name = "Light entity response snapshot tests",
) {
    val json = Json {
        encodeDefaults = false
        prettyPrint = true
        serializersModule = apiModuleSerializersModule
    }

    test(name = "Serializing light entity response succeeds with all attributes present") {
        val response = LightEntityResponse(
            identifier = "light.living-room",
            naming = EntityResponse.Naming(
                key = "light.living-room",
                qualifier = "dining-table",
            ),
            state = LightEntityResponse.State(
                onOff = controllable(true),
                brightness = controllable(0.5),
            ),
        )

        val encoded = json.encodeToString(serializer = EntityResponse.serializer(), value = response)

        expectThat(encoded)
            .isEqualTo(
                """
                    |{
                    |    "type": "light",
                    |    "identifier": "light.living-room",
                    |    "naming": {
                    |        "key": "light.living-room",
                    |        "qualifier": "dining-table"
                    |    },
                    |    "state": {
                    |        "onOff": {
                    |            "current": true,
                    |            "origin": "reported",
                    |            "control": "controllable"
                    |        },
                    |        "brightness": {
                    |            "current": 0.5,
                    |            "origin": "reported",
                    |            "control": "controllable"
                    |        }
                    |    }
                    |}
                """.trimMargin(),
            )
    }

    test(name = "Serializing light entity response succeeds with optional attributes missing") {
        val response = LightEntityResponse(
            identifier = "light.living-room",
            naming = EntityResponse.Naming(
                key = "light.living-room",
            ),
            state = LightEntityResponse.State(
                onOff = controllable(true),
                brightness = null,
            ),
        )

        val encoded = json.encodeToString(serializer = EntityResponse.serializer(), value = response)

        expectThat(encoded)
            .isEqualTo(
                """
                    |{
                    |    "type": "light",
                    |    "identifier": "light.living-room",
                    |    "naming": {
                    |        "key": "light.living-room"
                    |    },
                    |    "state": {
                    |        "onOff": {
                    |            "current": true,
                    |            "origin": "reported",
                    |            "control": "controllable"
                    |        }
                    |    }
                    |}
                """.trimMargin(),
            )
    }

    test(name = "Serializing light entity response succeeds with unknown state") {
        val response = LightEntityResponse(
            identifier = "light.living-room",
            naming = EntityResponse.Naming(
                key = "light.living-room",
            ),
            state = null,
        )

        val encoded = json.encodeToString(serializer = EntityResponse.serializer(), value = response)

        expectThat(encoded)
            .isEqualTo(
                """
                    |{
                    |    "type": "light",
                    |    "identifier": "light.living-room",
                    |    "naming": {
                    |        "key": "light.living-room"
                    |    }
                    |}
                """.trimMargin(),
            )
    }

    test(name = "Deserializing light entity response succeeds with all attributes present") {
        val encoded = """
            |{
            |    "type": "light",
            |    "identifier": "light.living-room",
            |    "naming": {
            |        "key": "light.living-room",
            |        "qualifier": "dining-table"
            |    },
            |    "state": {
            |        "onOff": {
            |            "current": true,
            |            "origin": "reported",
            |            "control": "controllable"
            |        },
            |        "brightness": {
            |            "current": 0.5,
            |            "origin": "reported",
            |            "control": "controllable"
            |        }
            |    }
            |}
        """.trimMargin()

        val decoded = json.decodeFromString<EntityResponse>(string = encoded)

        expectThat(decoded)
            .with(EntityResponse::identifier) {
                isEqualTo("light.living-room")
            }
            .with(EntityResponse::naming) {
                get(EntityResponse.Naming::key)
                    .isEqualTo("light.living-room")
                get(EntityResponse.Naming::qualifier)
                    .isEqualTo("dining-table")
            }
            .with(EntityResponse::state) {
                this
                    .isNotNull()
                    .isA<LightEntityResponse.State>()
                    .with(LightEntityResponse.State::onOff) { isEqualTo(controllable(true)) }
                    .with(LightEntityResponse.State::brightness) { isEqualTo(controllable(0.5)) }
            }
    }

    test(name = "Deserializing light entity response succeeds with optional attributes missing") {
        val encoded = """
            |{
            |    "type": "light",
            |    "identifier": "light.living-room",
            |    "naming": {
            |        "key": "light.living-room"
            |    },
            |    "state": {
            |        "onOff": {
            |            "current": true,
            |            "origin": "reported",
            |            "control": "controllable"
            |        }
            |    }
            |}
        """.trimMargin()

        val decoded = json.decodeFromString<EntityResponse>(string = encoded)

        expectThat(decoded)
            .with(EntityResponse::identifier) {
                isEqualTo("light.living-room")
            }
            .with(EntityResponse::naming) {
                get(EntityResponse.Naming::key)
                    .isEqualTo("light.living-room")
                get(EntityResponse.Naming::qualifier)
                    .isNull()
            }
            .with(EntityResponse::state) {
                this
                    .isNotNull()
                    .isA<LightEntityResponse.State>()
                    .with(LightEntityResponse.State::onOff) { isEqualTo(controllable(true)) }
                    .with(LightEntityResponse.State::brightness) { isNull() }
            }
    }

    test(name = "Deserializing light entity response succeeds with unknown state") {
        val encoded = """
            |{
            |    "type": "light",
            |    "identifier": "light.living-room",
            |    "naming": {
            |        "key": "light.living-room"
            |    }
            |}
        """.trimMargin()

        val decoded = json.decodeFromString<EntityResponse>(string = encoded)

        expectThat(decoded)
            .with(EntityResponse::identifier) {
                isEqualTo("light.living-room")
            }
            .with(EntityResponse::naming) {
                get(EntityResponse.Naming::key)
                    .isEqualTo("light.living-room")
                get(EntityResponse.Naming::qualifier)
                    .isNull()
            }
            .with(EntityResponse::state) { isNull() }
    }

    test(name = "Deserializing light entity response fails with missing identifier") {
        expectThrows<IllegalArgumentException> {
            val encoded = """
                |{
                |    "type": "light",
                |    "naming": {
                |        "key": "light.living-room"
                |    }
                |}
            """.trimMargin()

            json.decodeFromString<EntityResponse>(string = encoded)
        }
    }

    test(name = "Deserializing light entity response fails with missing required state") {
        expectThrows<IllegalArgumentException> {
            val encoded = """
                |{
                |    "type": "light",
                |    "identifier": "light.living-room",
                |    "naming": {
                |        "key": "light.living-room"
                |    },
                |    "state": {
                |        "brightness": {
                |            "current": 0.5,
                |            "origin": "reported",
                |            "control": "controllable"
                |        }
                |    }
                |}
            """.trimMargin()

            json.decodeFromString<EntityResponse>(string = encoded)
        }
    }
}
