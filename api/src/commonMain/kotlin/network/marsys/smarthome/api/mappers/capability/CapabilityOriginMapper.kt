package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.api.models.capability.CapabilityOrigin
import network.marsys.smarthome.domain.capability.Capability

object CapabilityOriginApiMapper : Mapper<Capability.Origin, CapabilityOrigin> {
    override fun invoke(source: Capability.Origin): CapabilityOrigin =
        when (source) {
            Capability.Origin.Reported -> CapabilityOrigin.Reported
            Capability.Origin.Computed -> CapabilityOrigin.Computed
        }
}

object CapabilityOriginDomainMapper : Mapper<CapabilityOrigin, Capability.Origin> {
    override fun invoke(source: CapabilityOrigin): Capability.Origin =
        when (source) {
            CapabilityOrigin.Reported -> Capability.Origin.Reported
            CapabilityOrigin.Computed -> Capability.Origin.Computed
        }
}
