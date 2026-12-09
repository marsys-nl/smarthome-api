package network.marsys.smarthome.api.models.entity

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.api.expectThrows
import dev.nmarsman.expect.assertions.hasMessage
import dev.nmarsman.expect.assertions.isEqualTo
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import network.marsys.smarthome.api.apiModuleSerializersModule

val ThermostatEntityResponseStatusSerializerTest by testSuite(
    name = "Thermostat entity response status serializer tests",
) {
    val json = Json {
        serializersModule = apiModuleSerializersModule
    }

    test(name = "Serializing a thermostat status should produce a string") {
        expectThat(
            subject = json.encodeToString(
                serializer = ThermostatEntityResponseStatusSerializer,
                value = ThermostatEntityResponse.Status.Heating,
            ),
        ).isEqualTo("\"heating\"")
    }

    test(name = "Deserializing a thermostat status from a string should succeed") {
        expectThat(
            subject = json.decodeFromString(
                deserializer = ThermostatEntityResponseStatusSerializer,
                string = "\"heating\"",
            ),
        ).isEqualTo(ThermostatEntityResponse.Status.Heating)
    }

    mapOf(
        "object" to """{"type":"heating"}""",
        "array" to """["heating"]""",
        "number" to "42",
        "boolean" to "true",
        "null" to "null",
    ).forEach { (kind, element) ->
        test(name = "Deserializing a thermostat status should fail if the element is $kind") {
            expectThrows<SerializationException> {
                json.decodeFromString(
                    deserializer = ThermostatEntityResponseStatusSerializer,
                    string = element,
                )
            }.hasMessage("Unsupported type: $element")
        }
    }
}
