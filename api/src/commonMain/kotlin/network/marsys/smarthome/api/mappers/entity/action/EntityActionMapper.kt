package network.marsys.smarthome.api.mappers.entity.action

import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.api.models.entity.action.EntityActionRequest
import network.marsys.smarthome.domain.capability.Brightness
import network.marsys.smarthome.domain.capability.ChildLock
import network.marsys.smarthome.domain.capability.Movement
import network.marsys.smarthome.domain.capability.OnOff
import network.marsys.smarthome.domain.capability.ScheduledMode
import network.marsys.smarthome.domain.capability.TargetTemperature
import network.marsys.smarthome.domain.capability.WindowDetection
import network.marsys.smarthome.domain.entity.Entity
import network.marsys.smarthome.domain.entity.EntityIdentifier
import network.marsys.smarthome.domain.unit.celsius
import network.marsys.smarthome.domain.unit.percent

object EntityActionApiMapper : Mapper<Entity.Action, EntityActionRequest?> {
    override fun invoke(source: Entity.Action): EntityActionRequest? =
        when (source) {
            is Brightness.SetBrightness ->
                EntityActionRequest.SetBrightness(
                    entity = source.entity.value,
                    brightness = source.brightness.value,
                )

            is Movement.Move.Open ->
                EntityActionRequest.Open(
                    entity = source.entity.value,
                )

            is Movement.Move.Close ->
                EntityActionRequest.Close(
                    entity = source.entity.value,
                )

            is Movement.Move.Stop ->
                EntityActionRequest.Stop(
                    entity = source.entity.value,
                )

            is OnOff.Toggle.On ->
                EntityActionRequest.TurnOn(
                    entity = source.entity.value,
                )

            is OnOff.Toggle.Off ->
                EntityActionRequest.TurnOff(
                    entity = source.entity.value,
                )

            is TargetTemperature.SetTargetTemperature ->
                EntityActionRequest.SetTargetTemperature(
                    entity = source.entity.value,
                    temperature = source.temperature.value,
                )

            is ChildLock.Toggle.On ->
                EntityActionRequest.EnableChildLock(
                    entity = source.entity.value,
                )

            is ChildLock.Toggle.Off ->
                EntityActionRequest.DisableChildLock(
                    entity = source.entity.value,
                )

            is ScheduledMode.Toggle.On ->
                EntityActionRequest.EnableScheduledMode(
                    entity = source.entity.value,
                )

            is ScheduledMode.Toggle.Off ->
                EntityActionRequest.DisableScheduledMode(
                    entity = source.entity.value,
                )

            is WindowDetection.Toggle.On ->
                EntityActionRequest.EnableWindowDetection(
                    entity = source.entity.value,
                )

            is WindowDetection.Toggle.Off ->
                EntityActionRequest.DisableWindowDetection(
                    entity = source.entity.value,
                )

            else -> null
        }
}

object EntityActionDomainMapper : Mapper<EntityActionRequest, Entity.Action> {
    override fun invoke(source: EntityActionRequest): Entity.Action =
        when (source) {
            is EntityActionRequest.SetBrightness ->
                Brightness.SetBrightness(
                    entity = EntityIdentifier(source.entity),
                    brightness = source.brightness.percent,
                )

            is EntityActionRequest.Open ->
                Movement.Move.Open(
                    entity = EntityIdentifier(source.entity),
                )

            is EntityActionRequest.Close ->
                Movement.Move.Close(
                    entity = EntityIdentifier(source.entity),
                )

            is EntityActionRequest.Stop ->
                Movement.Move.Stop(
                    entity = EntityIdentifier(source.entity),
                )

            is EntityActionRequest.TurnOn ->
                OnOff.Toggle.On(
                    entity = EntityIdentifier(source.entity),
                )

            is EntityActionRequest.TurnOff ->
                OnOff.Toggle.Off(
                    entity = EntityIdentifier(source.entity),
                )

            is EntityActionRequest.SetTargetTemperature ->
                TargetTemperature.SetTargetTemperature(
                    entity = EntityIdentifier(source.entity),
                    temperature = source.temperature.celsius,
                )

            is EntityActionRequest.EnableChildLock ->
                ChildLock.Toggle.On(
                    entity = EntityIdentifier(source.entity),
                )

            is EntityActionRequest.DisableChildLock ->
                ChildLock.Toggle.Off(
                    entity = EntityIdentifier(source.entity),
                )

            is EntityActionRequest.EnableScheduledMode ->
                ScheduledMode.Toggle.On(
                    entity = EntityIdentifier(source.entity),
                )

            is EntityActionRequest.DisableScheduledMode ->
                ScheduledMode.Toggle.Off(
                    entity = EntityIdentifier(source.entity),
                )

            is EntityActionRequest.EnableWindowDetection ->
                WindowDetection.Toggle.On(
                    entity = EntityIdentifier(source.entity),
                )

            is EntityActionRequest.DisableWindowDetection ->
                WindowDetection.Toggle.Off(
                    entity = EntityIdentifier(source.entity),
                )
        }
}
