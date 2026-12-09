package network.marsys.smarthome.api.models.entity

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.api.expectThrows
import dev.nmarsman.expect.assertions.isEqualTo
import kotlinx.serialization.json.Json
import network.marsys.smarthome.api.apiModuleSerializersModule
import network.marsys.smarthome.api.helper.controllable
import network.marsys.smarthome.api.helper.readOnly
import kotlin.time.Instant

val SystemEntityResponseSnapshotTest by testSuite(
    name = "System entity response snapshot tests",
) {
    val json = Json {
        encodeDefaults = false
        prettyPrint = true
        serializersModule = apiModuleSerializersModule
    }

    val system = SystemEntityResponse(
        identifier = "system.smarthome",
        naming = EntityResponse.Naming(
            key = "system.smarthome-hub",
        ),
        state = SystemEntityResponse.State(
            host = SystemEntityResponse.Host(
                device = SystemEntityResponse.Device(
                    manufacturer = "Raspberry",
                    model = "Raspberry 5",
                    architecture = "arm64",
                    physicalCores = 4,
                    logicalCores = 8,
                ),
                operatingSystem = SystemEntityResponse.OperatingSystem(
                    description = "Raspbian OS",
                    family = "Linux",
                    version = "11.0",
                    bitness = 64,
                ),
            ),
            processor = SystemEntityResponse.Processor(
                load = readOnly(0.15),
                temperature = readOnly(55.0),
            ),
            memory = SystemEntityResponse.Memory(
                total = readOnly(8.0),
                available = readOnly(4.0),
                swap = SystemEntityResponse.Swap(
                    total = readOnly(2.0),
                    available = readOnly(1.0),
                ),
            ),
            SystemEntityResponse.StartedAt(
                host = Instant.parse("2026-09-01T00:00:00Z"),
                application = Instant.parse("2026-09-01T00:01:00Z"),
            ),
        ),
    )

    test(name = "Serializing system entity response succeeds with all attributes present") {
        val encoded = json.encodeToString(serializer = EntityResponse.serializer(), value = system)

        expectThat(encoded)
            .isEqualTo(
                """
                    |{
                    |    "type": "system",
                    |    "identifier": "system.smarthome",
                    |    "naming": {
                    |        "key": "system.smarthome-hub"
                    |    },
                    |    "state": {
                    |        "host": {
                    |            "device": {
                    |                "manufacturer": "Raspberry",
                    |                "model": "Raspberry 5",
                    |                "architecture": "arm64",
                    |                "physicalCores": 4,
                    |                "logicalCores": 8
                    |            },
                    |            "os": {
                    |                "description": "Raspbian OS",
                    |                "family": "Linux",
                    |                "version": "11.0",
                    |                "bitness": 64
                    |            }
                    |        },
                    |        "processor": {
                    |            "load": {
                    |                "current": 0.15,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            },
                    |            "temperature": {
                    |                "current": 55.0,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            }
                    |        },
                    |        "memory": {
                    |            "total": {
                    |                "current": 8.0,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            },
                    |            "available": {
                    |                "current": 4.0,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            },
                    |            "swap": {
                    |                "total": {
                    |                    "current": 2.0,
                    |                    "origin": "reported",
                    |                    "control": "read-only"
                    |                },
                    |                "available": {
                    |                    "current": 1.0,
                    |                    "origin": "reported",
                    |                    "control": "read-only"
                    |                }
                    |            }
                    |        },
                    |        "startedAt": {
                    |            "host": "2026-09-01T00:00:00Z",
                    |            "application": "2026-09-01T00:01:00Z"
                    |        }
                    |    }
                    |}
                """.trimMargin(),
            )
    }

    test(name = "Serializing system entity response succeeds with optional attributes missing") {
        val encoded = json.encodeToString(
            serializer = EntityResponse.serializer(),
            value = system.copy(
                state = system.state?.copy(
                    host = system.state.host.copy(
                        operatingSystem = system.state.host.operatingSystem.copy(
                            version = null,
                        ),
                    ),
                    processor = system.state.processor.copy(
                        temperature = null,
                    ),
                ),
            ),
        )

        expectThat(encoded)
            .isEqualTo(
                """
                    |{
                    |    "type": "system",
                    |    "identifier": "system.smarthome",
                    |    "naming": {
                    |        "key": "system.smarthome-hub"
                    |    },
                    |    "state": {
                    |        "host": {
                    |            "device": {
                    |                "manufacturer": "Raspberry",
                    |                "model": "Raspberry 5",
                    |                "architecture": "arm64",
                    |                "physicalCores": 4,
                    |                "logicalCores": 8
                    |            },
                    |            "os": {
                    |                "description": "Raspbian OS",
                    |                "family": "Linux",
                    |                "bitness": 64
                    |            }
                    |        },
                    |        "processor": {
                    |            "load": {
                    |                "current": 0.15,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            }
                    |        },
                    |        "memory": {
                    |            "total": {
                    |                "current": 8.0,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            },
                    |            "available": {
                    |                "current": 4.0,
                    |                "origin": "reported",
                    |                "control": "read-only"
                    |            },
                    |            "swap": {
                    |                "total": {
                    |                    "current": 2.0,
                    |                    "origin": "reported",
                    |                    "control": "read-only"
                    |                },
                    |                "available": {
                    |                    "current": 1.0,
                    |                    "origin": "reported",
                    |                    "control": "read-only"
                    |                }
                    |            }
                    |        },
                    |        "startedAt": {
                    |            "host": "2026-09-01T00:00:00Z",
                    |            "application": "2026-09-01T00:01:00Z"
                    |        }
                    |    }
                    |}
                """.trimMargin(),
            )
    }

    test(name = "Serializing system entity response succeeds with unknown state") {
        val response = SystemEntityResponse(
            identifier = "system.smarthome",
            naming = EntityResponse.Naming(
                key = "system.smarthome-hub",
            ),
            state = null,
        )

        val encoded = json.encodeToString(serializer = EntityResponse.serializer(), value = response)

        expectThat(encoded)
            .isEqualTo(
                """
                    |{
                    |    "type": "system",
                    |    "identifier": "system.smarthome",
                    |    "naming": {
                    |        "key": "system.smarthome-hub"
                    |    }
                    |}
                """.trimMargin(),
            )
    }

    test(name = "Deserializing system entity response fails with missing identifier") {
        expectThrows<IllegalArgumentException> {
            val encoded = """
                |{
                |    "type": "system",
                |}
            """.trimMargin()

            json.decodeFromString<EntityResponse>(string = encoded)
        }
    }

    test(name = "Deserializing system entity response fails with missing required state") {
        expectThrows<IllegalArgumentException> {
            val encoded = """
                |{
                |    "type": "system",
                |    "identifier": "system.smarthome",
                |    "state": {
                |        "host": {
                |            "os": {
                |                "version": "11.0"
                |            }
                |        },
                |        "processor": {
                |            "temperature": 55.0
                |        }
                |    }
                |}
            """.trimMargin()

            json.decodeFromString<EntityResponse>(string = encoded)
        }
    }
}
