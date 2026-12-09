package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.ScheduledMode

object ScheduledModeApiMapper : Mapper<ScheduledMode, Boolean> {
    override fun invoke(source: ScheduledMode) = source.current
}

object ScheduledModeDomainMapper : CapabilityDomainMapper<Boolean, ScheduledMode> {
    override fun invoke(source: Boolean, context: Capability.Context, control: Capability.Control) =
        ScheduledMode(
            current = source,
            context = context,
            control = control,
        )
}
