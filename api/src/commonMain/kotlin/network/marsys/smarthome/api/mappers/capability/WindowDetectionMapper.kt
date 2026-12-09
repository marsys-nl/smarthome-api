package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.WindowDetection

object WindowDetectionApiMapper : Mapper<WindowDetection, Boolean> {
    override fun invoke(source: WindowDetection) = source.current
}

object WindowDetectionDomainMapper : CapabilityDomainMapper<Boolean, WindowDetection> {
    override fun invoke(source: Boolean, context: Capability.Context, control: Capability.Control) =
        WindowDetection(
            current = source,
            context = context,
            control = control,
        )
}
