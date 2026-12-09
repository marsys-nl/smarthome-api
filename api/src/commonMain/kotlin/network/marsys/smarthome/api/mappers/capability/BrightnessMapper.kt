package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Brightness
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.unit.percent

object BrightnessApiMapper : Mapper<Brightness, Double> {
    override fun invoke(source: Brightness) = source.current.value
}

object BrightnessDomainMapper : CapabilityDomainMapper<Double, Brightness> {
    override fun invoke(source: Double, context: Capability.Context, control: Capability.Control) =
        Brightness(
            current = source.percent,
            context = context,
            control = control,
        )
}
