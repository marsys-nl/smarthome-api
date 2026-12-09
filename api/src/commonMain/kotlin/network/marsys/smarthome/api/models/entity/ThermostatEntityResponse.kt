package network.marsys.smarthome.api.models.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.JsonTransformingSerializer
import kotlinx.serialization.json.jsonObject
import network.marsys.smarthome.api.models.capability.CapabilityValue
import network.marsys.smarthome.api.models.platform.ContextElementMessage
import network.marsys.smarthome.domain.capability.WindowDetection

@Serializable
@SerialName("thermostat")
data class ThermostatEntityResponse(
    override val identifier: String,
    override val naming: EntityResponse.Naming,
    override val state: State? = null,
) : EntityResponse {
    @Serializable
    data class State(
        @SerialName("onOff")
        val onOff: CapabilityValue.Simple<Boolean>,
        @SerialName("mode")
        val mode: CapabilityValue.Simple<String>,
        @SerialName("status")
        val status: CapabilityValue.Simple<
            @Serializable(with = ThermostatEntityResponseStatusSerializer::class)
            Status,
            >,
        @SerialName("temperatures")
        val temperatures: Temperatures,
        @SerialName("childLock")
        val childLock: CapabilityValue.Simple<Boolean>? = null,
        @SerialName("windowDetection")
        val windowDetection: CapabilityValue.Simple<Boolean>? = null,
        @SerialName("scheduledMode")
        val scheduledMode: CapabilityValue.Simple<Boolean>? = null,
    ) : EntityResponse.State

    @Serializable
    data class Temperatures(
        val target: CapabilityValue.Simple<Double>,
        val current: CapabilityValue.Simple<Double>,
        val outdoor: CapabilityValue.Simple<Double>? = null,
    )

    @Serializable
    sealed interface Status {
        @Serializable
        @SerialName("idle")
        data object Idle : Status

        @Serializable
        @SerialName("heating")
        data object Heating : Status

        @Serializable
        @SerialName("cooling")
        data object Cooling : Status

        @Serializable
        @SerialName("off")
        data object Off : Status
    }
}

internal object ThermostatEntityResponseStatusSerializer : JsonTransformingSerializer<ThermostatEntityResponse.Status>(
    tSerializer = ThermostatEntityResponse.Status.serializer(),
) {
    override fun transformSerialize(element: JsonElement): JsonElement =
        element.jsonObject.getValue("type")

    override fun transformDeserialize(element: JsonElement): JsonElement =
        when (element) {
            is JsonPrimitive if element.isString ->
                JsonObject(mapOf("type" to element))

            else ->
                throw SerializationException("Unsupported type: $element")
        }
}
