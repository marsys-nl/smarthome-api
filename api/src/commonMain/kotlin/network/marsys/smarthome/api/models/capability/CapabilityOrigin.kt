package network.marsys.smarthome.api.models.capability

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class CapabilityOrigin {
    @SerialName("reported")
    Reported,

    @SerialName("computed")
    Computed,
}
