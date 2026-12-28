package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.domain.capability.Brightness
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.unit.percent

object BrightnessDomainMapper : CapabilityDomainMapper<Double, Brightness> {
    override fun invoke(source: Double, context: Capability.Context, control: Capability.Control) =
        Brightness(
            current = source.percent,
            context = context,
            control = control,
        )
}
