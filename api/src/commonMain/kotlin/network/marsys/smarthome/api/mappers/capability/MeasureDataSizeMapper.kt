package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.MeasureDataSize
import network.marsys.smarthome.domain.unit.bytes

object MeasureDataSizeApiMapper : Mapper<MeasureDataSize, Double> {
    override fun invoke(source: MeasureDataSize) = source.current.value
}

object MeasureDataSizeDomainMapper : CapabilityDomainMapper<Double, MeasureDataSize> {
    override fun invoke(source: Double, context: Capability.Context, control: Capability.Control) =
        MeasureDataSize(
            current = source.bytes,
            context = context,
        )
}
