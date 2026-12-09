package network.marsys.smarthome.api.models.capability

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class CapabilityControl {
    @SerialName("read-only")
    ReadOnly,

    @SerialName("controllable")
    Controllable,
}
