package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.ThermostatMode

object ThermostatModeApiMapper : Mapper<ThermostatMode, String> {
    override fun invoke(source: ThermostatMode) = source.current.name
}

object ThermostatModeDomainMapper : CapabilityDomainMapper<String, ThermostatMode> {
    override fun invoke(source: String, context: Capability.Context, control: Capability.Control) =
        ThermostatMode(
            current = ThermostatMode.Mode.valueOf(source),
            context = context,
            control = control,
        )
}
