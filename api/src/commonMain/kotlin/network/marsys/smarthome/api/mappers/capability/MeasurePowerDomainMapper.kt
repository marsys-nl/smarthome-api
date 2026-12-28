package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.MeasurePower
import network.marsys.smarthome.domain.unit.watts

object MeasurePowerDomainMapper : CapabilityDomainMapper<Double, MeasurePower> {
    override fun invoke(source: Double, context: Capability.Context, control: Capability.Control) =
        MeasurePower(
            current = source.watts,
            context = context,
        )
}
