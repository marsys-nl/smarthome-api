package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.Movement

object MovementApiMapper : Mapper<Movement, String> {
    override fun invoke(source: Movement) = source.current.name
}

object MovementDomainMapper : CapabilityDomainMapper<String, Movement> {
    override fun invoke(source: String, context: Capability.Context, control: Capability.Control) =
        Movement(
            current = Movement.Direction.valueOf(source),
            context = context,
            control = control,
        )
}
