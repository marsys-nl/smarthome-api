package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.OnOff

object OnOffApiMapper : Mapper<OnOff, Boolean> {
    override fun invoke(source: OnOff) = source.current
}

object OnOffDomainMapper : CapabilityDomainMapper<Boolean, OnOff> {
    override fun invoke(source: Boolean, context: Capability.Context, control: Capability.Control): OnOff =
        OnOff(
            current = source,
            context = context,
            control = control,
        )
}
