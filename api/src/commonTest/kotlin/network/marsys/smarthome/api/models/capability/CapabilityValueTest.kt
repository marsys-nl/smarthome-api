package network.marsys.smarthome.api.models.capability

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.assertions.isEqualTo
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.encodeToJsonElement
import network.marsys.smarthome.api.apiModuleSerializersModule

val CapabilityValueTest by testSuite(
    name = "Capability value tests",
) {
    val json = Json {
        encodeDefaults = false
        serializersModule = apiModuleSerializersModule
    }

    testSuite(
        name = "Capability value serialization",
    ) {
        val origins = mapOf(
            CapabilityOrigin.Reported to "reported",
            CapabilityOrigin.Computed to "computed",
        )

        val controls = mapOf(
            CapabilityControl.Controllable to "controllable",
            CapabilityControl.ReadOnly to "read-only",
        )

        origins.forEach { (origin, serializedOrigin) ->
            controls.forEach { (control, serializedControl) ->
                val capability = CapabilityValue.Simple(
                    current = true,
                    origin = origin,
                    control = control,
                )

                val encoded = """
                    {
                        "current": true,
                        "origin": "$serializedOrigin",
                        "control": "$serializedControl"
                    }
                """.trimIndent()

                test(name = "Serializing a capability with origin $origin and control $control") {
                    expectThat(subject = json.encodeToJsonElement(capability))
                        .isEqualTo(json.parseToJsonElement(encoded))
                }

                test(name = "Deserializing a capability with origin $origin and control $control") {
                    expectThat(
                        subject = json.decodeFromString<CapabilityValue.Simple<Boolean>>(
                            string = encoded,
                        ),
                    ).isEqualTo(capability)
                }
            }
        }
    }
}
