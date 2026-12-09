package network.marsys.smarthome.api.models.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.JsonTransformingSerializer
import kotlinx.serialization.json.jsonObject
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
        val onOff: Boolean,
        val mode: String,
        @Serializable(with = ThermostatEntityResponseStatusSerializer::class)
        val status: Status,
        val temperatures: Temperatures,
        @SerialName("child-lock")
        val childLock: Boolean?,
        @SerialName("window-detection")
        val windowDetection: Boolean?,
        @SerialName("scheduled-mode")
        val scheduledMode: Boolean?,
    ) : EntityResponse.State

    @Serializable
    data class Temperatures(
        val target: Double,
        val current: Double,
        val outdoor: Double?,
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
