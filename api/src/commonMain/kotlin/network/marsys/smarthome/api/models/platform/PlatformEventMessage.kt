package network.marsys.smarthome.api.models.platform

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import network.marsys.smarthome.api.models.entity.EntityResponse

@Serializable
sealed interface PlatformEventMessage {
    @Serializable
    @SerialName("capability-updated")
    data class CapabilityUpdated(
        val identifier: String,
        val capability: CapabilityMessage,
        val occurredAt: String,
    ) : PlatformEventMessage

    @Serializable
    @SerialName("entity-updated")
    data class EntityUpdated(
        val entity: EntityResponse,
        val occurredAt: String,
    ) : PlatformEventMessage
}
