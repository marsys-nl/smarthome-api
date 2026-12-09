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
import network.marsys.smarthome.api.helper.readOnly
import network.marsys.smarthome.domain.capability.Movement
import network.marsys.smarthome.domain.capability.Movement.Direction.Idle

val ShutterEntityResponseSnapshotTest by testSuite(
    name = "Shutter entity response snapshot tests",
) {
    val json = Json {
        encodeDefaults = false
        prettyPrint = true
        serializersModule = apiModuleSerializersModule
    }

    test(name = "Serializing shutter entity response succeeds") {
        val response = ShutterEntityResponse(
            identifier = "shutter.living-room",
            naming = EntityResponse.Naming(
                key = "shutter.kitchen",
            ),
            state = ShutterEntityResponse.State(
                control = CoverControlResponse(
                    movement = controllable(Idle.name),
                    opened = readOnly(true),
                    position = readOnly(50.0),
                ),
            ),
        )

        val encoded = json.encodeToString(serializer = EntityResponse.serializer(), value = response)

        expectThat(encoded)
            .isEqualTo(
                """
                    |{
                    |    "type": "shutter",
                    |    "identifier": "shutter.living-room",
                    |    "naming": {
                    |        "key": "shutter.kitchen"
                    |    },
                    |    "state": {
                    |        "control": {
                    |            "opened": {
                    |                "current": true,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            },
                    |            "movement": {
                    |                "current": "Idle",
                    |                "origin": "reported",
                    |                "control": "controllable"
                    |            },
                    |            "position": {
                    |                "current": 50.0,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            }
                    |        }
                    |    }
                    |}
                """.trimMargin(),
            )
    }

    test(name = "Serializing shutter entity response succeeds with unknown state") {
        val response = ShutterEntityResponse(
            identifier = "shutter.living-room",
            naming = EntityResponse.Naming(
                key = "shutter.living-room",
            ),
            state = null,
        )

        val encoded = json.encodeToString(serializer = EntityResponse.serializer(), value = response)

        expectThat(encoded)
            .isEqualTo(
                """
                    |{
                    |    "type": "shutter",
                    |    "identifier": "shutter.living-room",
                    |    "naming": {
                    |        "key": "shutter.living-room"
                    |    }
                    |}
                """.trimMargin(),
            )
    }

    test(name = "Deserializing shutter entity response succeeds") {
        val encoded = """
            |{
            |    "type": "shutter",
            |    "identifier": "shutter.living-room",
            |    "naming": {
            |        "key": "shutter.living-room"
            |    },
            |    "state": {
            |        "control": {
            |            "opened": {
            |                "current": true,
            |                "origin": "reported",
            |                "control": "read-only"
            |            },
            |            "movement": {
            |                "current": "Idle",
            |                "origin": "reported",
            |                "control": "controllable"
            |            },
            |            "position": {
            |                "current": 50.0,
            |                "origin": "reported",
            |                "control": "read-only"
            |            }
            |        }
            |    }
            |}
        """.trimMargin()

        val decoded = json.decodeFromString<EntityResponse>(string = encoded)

        expectThat(decoded)
            .get(EntityResponse::state)
            .isA<ShutterEntityResponse.State>()
            .get(ShutterEntityResponse.State::control)
            .isA<CoverControlResponse>()
            .with(CoverControlResponse::movement) { isEqualTo(controllable(Idle.name)) }
            .with(CoverControlResponse::opened) { isEqualTo(readOnly(true)) }
            .with(CoverControlResponse::position) { isEqualTo(readOnly(50.0)) }
    }

    test(name = "Deserializing shutter entity response succeeds with unknown state") {
        val encoded = """
            |{
            |    "type": "shutter",
            |    "identifier": "shutter.living-room",
            |    "naming": {
            |        "key": "shutter.living-room"
            |    }
            |}
        """.trimMargin()

        val decoded = json.decodeFromString<EntityResponse>(string = encoded)

        expectThat(decoded)
            .get(EntityResponse::state)
            .isNull()
    }
}
