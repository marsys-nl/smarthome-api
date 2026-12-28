package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.MeasureLoad
import network.marsys.smarthome.domain.unit.percent

object MeasureLoadDomainMapper : CapabilityDomainMapper<Double, MeasureLoad> {
    override fun invoke(source: Double, context: Capability.Context, control: Capability.Control) =
        MeasureLoad(
            current = source.percent,
            context = context,
        )
}
