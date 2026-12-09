package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.MeasureTemperature
import network.marsys.smarthome.domain.unit.celsius

object MeasureTemperatureApiMapper : Mapper<MeasureTemperature, Double> {
    override fun invoke(source: MeasureTemperature) = source.current.value
}

object MeasureTemperatureDomainMapper : CapabilityDomainMapper<Double, MeasureTemperature> {
    override fun invoke(source: Double, context: Capability.Context, control: Capability.Control) =
        MeasureTemperature(
            current = source.celsius,
            context = context,
        )
}
