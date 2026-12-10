package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.api.models.entity.ThermostatEntityResponse
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.ThermostatMode
import network.marsys.smarthome.domain.capability.ThermostatStatus

object ThermostatStatusApiMapper : Mapper<ThermostatStatus, ThermostatEntityResponse.Status> {
    override fun invoke(source: ThermostatStatus): ThermostatEntityResponse.Status = when (source.current) {
        ThermostatStatus.Status.Idle -> ThermostatEntityResponse.Status.Idle
        ThermostatStatus.Status.Heating -> ThermostatEntityResponse.Status.Heating
        ThermostatStatus.Status.Cooling -> ThermostatEntityResponse.Status.Cooling
        ThermostatStatus.Status.Off -> ThermostatEntityResponse.Status.Off
    }
}

object ThermostatStatusDomainMapper : CapabilityDomainMapper<ThermostatEntityResponse.Status, ThermostatStatus> {
    override fun invoke(
        source: ThermostatEntityResponse.Status,
        context: Capability.Context,
        control: Capability.Control,
    ) =
        ThermostatStatus(
            current = when (source) {
                ThermostatEntityResponse.Status.Idle -> ThermostatStatus.Status.Idle
                ThermostatEntityResponse.Status.Heating -> ThermostatStatus.Status.Heating
                ThermostatEntityResponse.Status.Cooling -> ThermostatStatus.Status.Cooling
                ThermostatEntityResponse.Status.Off -> ThermostatStatus.Status.Off
            },
            context = context,
            control = control,
        )
}
