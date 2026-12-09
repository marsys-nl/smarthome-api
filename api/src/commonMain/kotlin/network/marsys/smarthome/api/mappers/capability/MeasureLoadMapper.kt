package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.MeasureLoad
import network.marsys.smarthome.domain.unit.percent

object MeasureLoadApiMapper : Mapper<MeasureLoad, Double> {
    override fun invoke(source: MeasureLoad) = source.current.value
}

object MeasureLoadDomainMapper : CapabilityDomainMapper<Double, MeasureLoad> {
    override fun invoke(source: Double, context: Capability.Context, control: Capability.Control) =
        MeasureLoad(
            current = source.percent,
            context = context,
        )
}
