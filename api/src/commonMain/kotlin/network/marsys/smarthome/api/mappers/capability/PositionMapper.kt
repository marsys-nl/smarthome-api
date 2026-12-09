package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.Position
import network.marsys.smarthome.domain.unit.percent

object PositionApiMapper : Mapper<Position, Double> {
    override fun invoke(source: Position) = source.current.value
}

object PositionDomainMapper : CapabilityDomainMapper<Double, Position> {
    override fun invoke(source: Double, context: Capability.Context, control: Capability.Control) =
        Position(
            current = source.percent,
            context = context,
        )
}
