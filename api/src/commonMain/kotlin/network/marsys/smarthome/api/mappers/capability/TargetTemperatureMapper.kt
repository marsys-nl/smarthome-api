package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.TargetTemperature
import network.marsys.smarthome.domain.unit.celsius

object TargetTemperatureApiMapper : Mapper<TargetTemperature, Double> {
    override fun invoke(source: TargetTemperature) = source.current.value
}

object TargetTemperatureDomainMapper : ContextAwareMapper<Double, TargetTemperature> {
    override fun invoke(source: Double, context: Capability.Context) =
        TargetTemperature(
            current = source.celsius,
            context = context,
        )
}
