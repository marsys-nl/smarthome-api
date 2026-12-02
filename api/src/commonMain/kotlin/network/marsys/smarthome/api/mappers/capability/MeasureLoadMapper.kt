package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.MeasureLoad
import network.marsys.smarthome.domain.unit.percent

object MeasureLoadApiMapper : Mapper<MeasureLoad, Double> {
    override fun invoke(source: MeasureLoad) = source.current.value
}

object MeasureLoadDomainMapper : ContextAwareMapper<Double, MeasureLoad> {
    override fun invoke(source: Double, context: Capability.Context) =
        MeasureLoad(
            current = source.percent,
            context = context,
        )
}
