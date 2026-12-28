package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.MeasureEnergy
import network.marsys.smarthome.domain.unit.joules

object MeasureEnergyDomainMapper : CapabilityDomainMapper<Double, MeasureEnergy> {
    override fun invoke(source: Double, context: Capability.Context, control: Capability.Control) =
        MeasureEnergy(
            current = source.joules,
            context = context,
        )
}
