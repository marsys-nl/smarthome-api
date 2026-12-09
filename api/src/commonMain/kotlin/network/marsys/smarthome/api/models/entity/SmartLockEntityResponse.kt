package network.marsys.smarthome.api.models.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import network.marsys.smarthome.api.models.capability.CapabilityValue

@Serializable
@SerialName("smart-lock")
data class SmartLockEntityResponse(
    override val identifier: String,
    override val naming: EntityResponse.Naming,
    override val state: State? = null,
) : EntityResponse {
    @Serializable
    data class State(
        val onOff: CapabilityValue.Simple<Boolean>,
    ) : EntityResponse.State
}
