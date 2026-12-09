package network.marsys.smarthome.api.helper

import network.marsys.smarthome.api.models.capability.CapabilityControl
import network.marsys.smarthome.api.models.capability.CapabilityOrigin
import network.marsys.smarthome.api.models.capability.CapabilityValue

internal fun <T : Any> controllable(
    current: T,
    origin: CapabilityOrigin = CapabilityOrigin.Reported,
): CapabilityValue.Simple<T> =
    CapabilityValue.Simple(
        current = current,
        origin = origin,
        control = CapabilityControl.Controllable,
    )

internal fun <T : Any> readOnly(
    current: T,
    origin: CapabilityOrigin = CapabilityOrigin.Reported,
): CapabilityValue.Simple<T> =
    CapabilityValue.Simple(
        current = current,
        origin = origin,
        control = CapabilityControl.ReadOnly,
    )
