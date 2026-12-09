package network.marsys.smarthome.api.models.entity

import kotlinx.serialization.Serializable
import network.marsys.smarthome.api.models.capability.CapabilityValue

@Serializable
data class CoverControlResponse(
    val opened: CapabilityValue.Simple<Boolean>,
    val movement: CapabilityValue.Simple<String>? = null,
    val position: CapabilityValue.Simple<Double>? = null,
)
