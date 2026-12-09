package network.marsys.smarthome.api.models.capability

import kotlinx.serialization.Serializable

sealed interface CapabilityValue<out T : Any> {
    val current: T
    val origin: CapabilityOrigin
    val control: CapabilityControl

    @Serializable
    data class Simple<out T : Any>(
        override val current: T,
        override val origin: CapabilityOrigin,
        override val control: CapabilityControl,
    ) : CapabilityValue<T>

    @Serializable
    data class Configured<out T : Any, C : Any>(
        override val current: T,
        override val origin: CapabilityOrigin,
        override val control: CapabilityControl,
        val configuration: C,
    ) : CapabilityValue<T>
}
