package network.marsys.smarthome.api.models.entity

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.api.expectThrows
import dev.nmarsman.expect.assertions.hasMessage
import dev.nmarsman.expect.assertions.isA
import dev.nmarsman.expect.assertions.isEqualTo
import dev.nmarsman.expect.assertions.isNull
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import network.marsys.smarthome.api.apiModuleSerializersModule
import network.marsys.smarthome.api.helper.controllable
import network.marsys.smarthome.api.helper.readOnly
import network.marsys.smarthome.domain.capability.ThermostatMode.Mode

val ThermostatEntityResponseSnapshotTest by testSuite(
    name = "Thermostat entity response snapshot tests",
) {
    val json = Json {
        encodeDefaults = false
        prettyPrint = true
        serializersModule = apiModuleSerializersModule
    }

    test(name = "Serializing thermostat entity response succeeds") {
        val response = ThermostatEntityResponse(
            identifier = "thermostat.living-room",
            naming = EntityResponse.Naming(
                key = "thermostat.living-room",
            ),
            state = ThermostatEntityResponse.State(
                onOff = controllable(true),
                mode = controllable(Mode.Auto.name),
                status = controllable(ThermostatEntityResponse.Status.Heating),
                temperatures = ThermostatEntityResponse.Temperatures(
                    target = readOnly(25.0),
                    current = readOnly(20.5),
                    outdoor = readOnly(8.5),
                ),
                childLock = controllable(true),
                windowDetection = controllable(true),
                scheduledMode = controllable(false),
            ),
        )

        val encoded = json.encodeToString(serializer = EntityResponse.serializer(), value = response)

        expectThat(encoded)
            .isEqualTo(
                """
                    |{
                    |    "type": "thermostat",
                    |    "identifier": "thermostat.living-room",
                    |    "naming": {
                    |        "key": "thermostat.living-room"
                    |    },
                    |    "state": {
                    |        "onOff": {
                    |            "current": true,
                    |            "origin": "reported",
                    |            "control": "controllable"
                    |        },
                    |        "mode": {
                    |            "current": "Auto",
                    |            "origin": "reported",
                    |            "control": "controllable"
                    |        },
                    |        "status": {
                    |            "current": "heating",
                    |            "origin": "reported",
                    |            "control": "controllable"
                    |        },
                    |        "temperatures": {
                    |            "target": {
                    |                "current": 25.0,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            },
                    |            "current": {
                    |                "current": 20.5,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            },
                    |            "outdoor": {
                    |                "current": 8.5,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            }
                    |        },
                    |        "childLock": {
                    |            "current": true,
                    |            "origin": "reported",
                    |            "control": "controllable"
                    |        },
                    |        "windowDetection": {
                    |            "current": true,
                    |            "origin": "reported",
                    |            "control": "controllable"
                    |        },
                    |        "scheduledMode": {
                    |            "current": false,
                    |            "origin": "reported",
                    |            "control": "controllable"
                    |        }
                    |    }
                    |}
                """.trimMargin(),
            )
    }

    test(name = "Serializing thermostat entity response succeeds with unknown state") {
        val response = ThermostatEntityResponse(
            identifier = "thermostat.living-room",
            naming = EntityResponse.Naming(
                key = "thermostat.living-room",
            ),
            state = null,
        )

        val encoded = json.encodeToString(serializer = EntityResponse.serializer(), value = response)

        expectThat(encoded)
            .isEqualTo(
                """
                    |{
                    |    "type": "thermostat",
                    |    "identifier": "thermostat.living-room",
                    |    "naming": {
                    |        "key": "thermostat.living-room"
                    |    }
                    |}
                """.trimMargin(),
            )
    }

    test(name = "Deserializing thermostat entity response succeeds") {
        val encoded = """
            |{
            |    "type": "thermostat",
            |    "identifier": "thermostat.living-room",
            |    "naming": {
            |        "key": "thermostat.living-room"
            |    },
            |    "state": {
            |        "onOff": {
            |            "current": true,
            |            "origin": "reported",
            |            "control": "controllable"
            |        },
            |        "mode": {
            |            "current": "Auto",
            |            "origin": "reported",
            |            "control": "controllable"
            |        },
            |        "status": {
            |            "current": "heating",
            |            "origin": "reported",
            |            "control": "controllable"
            |        },
            |        "temperatures": {
            |            "target": {
            |                "current": 25.0,
            |                "origin": "reported",
            |                "control": "read-only"
            |            },
            |            "current": {
            |                "current": 20.5,
            |                "origin": "reported",
            |                "control": "read-only"
            |            },
            |            "outdoor": {
            |                "current": 8.5,
            |                "origin": "reported",
            |                "control": "read-only"
            |            }
            |        },
            |        "childLock": {
            |            "current": true,
            |            "origin": "reported",
            |            "control": "controllable"
            |        },
            |        "windowDetection": {
            |            "current": true,
            |            "origin": "reported",
            |            "control": "controllable"
            |        },
            |        "scheduledMode": {
            |            "current": false,
            |            "origin": "reported",
            |            "control": "controllable"
            |        }
            |    }
            |}
        """.trimMargin()

        val decoded = json.decodeFromString<EntityResponse>(string = encoded)

        expectThat(decoded)
            .get(EntityResponse::state)
            .isA<ThermostatEntityResponse.State>()
    }

    test(name = "Deserializing thermostat entity response succeeds with unknown state") {
        val encoded = """
            |{
            |    "type": "thermostat",
            |    "identifier": "thermostat.living-room",
            |    "naming": {
            |        "key": "thermostat.living-room"
            |    }
            |}
        """.trimMargin()

        val decoded = json.decodeFromString<EntityResponse>(string = encoded)

        expectThat(decoded)
            .get(EntityResponse::state)
            .isNull()
    }

    listOf(
        ThermostatEntityResponse.Status.Idle,
        ThermostatEntityResponse.Status.Heating,
        ThermostatEntityResponse.Status.Cooling,
        ThermostatEntityResponse.Status.Off,
    ).forEach {
        test(name = "Serializing and deserializing thermostat entity statuses succeed") {
            val encoded = json.encodeToString(
                serializer = ThermostatEntityResponse.Status.serializer(),
                value = it,
            )

            val decoded = json.decodeFromString(
                deserializer = ThermostatEntityResponse.Status.serializer(),
                string = encoded,
            )

            expectThat(decoded)
                .isEqualTo(it)
        }
    }

//    mapOf(
//        "object" to """{"type":"heating"}""",
//        "array" to """["heating"]""",
//        "number" to "42",
//        "boolean" to "true",
//        "null" to "null",
//    ).forEach { (kind, element) ->
//        test(name = "Deserialize thermostat entity status element fails if element is $kind") {
//            expectThrows<SerializationException> {
//                json.decodeFromString<EntityResponse>(
//                    string = """
//                        |{
//                        |    "type": "thermostat",
//                        |    "identifier": "thermostat.living-room",
//                        |    "naming": {
//                        |        "key": "thermostat.living-room"
//                        |    },
//                        |    "state": {
//                        |        "onOff": true,
//                        |        "mode": "Auto",
//                        |        "status": $element,
//                        |        "temperatures": {
//                        |            "target": 25.0,
//                        |            "current": 20.5,
//                        |            "outdoor": 8.5
//                        |        },
//                        |        "child-lock": true,
//                        |        "window-detection": true,
//                        |        "scheduled-mode": false
//                        |    }
//                        |}
//                    """.trimMargin(),
//                )
//            }.hasMessage("Unsupported type: $element")
//        }
//    }
}
