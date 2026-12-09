package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.api.models.capability.CapabilityControl
import network.marsys.smarthome.domain.capability.Capability

object CapabilityControlApiMapper : Mapper<Capability.Control, CapabilityControl> {
    override fun invoke(source: Capability.Control): CapabilityControl =
        when (source) {
            Capability.Control.ReadOnly -> CapabilityControl.ReadOnly
            Capability.Control.Controllable -> CapabilityControl.Controllable
        }
}

object CapabilityControlDomainMapper : Mapper<CapabilityControl, Capability.Control> {
    override fun invoke(source: CapabilityControl): Capability.Control =
        when (source) {
            CapabilityControl.ReadOnly -> Capability.Control.ReadOnly
            CapabilityControl.Controllable -> Capability.Control.Controllable
        }
}
