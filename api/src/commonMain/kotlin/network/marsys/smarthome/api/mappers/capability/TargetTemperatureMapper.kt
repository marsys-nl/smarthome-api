package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.api.mappers.QuantityCapabilityApiMapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.TargetTemperature
import network.marsys.smarthome.domain.unit.celsius

object TargetTemperatureApiMapper :
    Mapper<TargetTemperature, Double> by QuantityCapabilityApiMapper

object TargetTemperatureDomainMapper : CapabilityDomainMapper<Double, TargetTemperature> {
    override fun invoke(source: Double, context: Capability.Context, control: Capability.Control) =
        TargetTemperature(
            current = source.celsius,
            context = context,
            control = control,
        )
}
