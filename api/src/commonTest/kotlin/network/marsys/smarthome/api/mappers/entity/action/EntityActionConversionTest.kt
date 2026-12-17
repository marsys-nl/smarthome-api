package network.marsys.smarthome.api.mappers.entity.action

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.assertions.isEqualTo
import kotlinx.serialization.json.Json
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

val EntityActionConversionTest by testSuite(
    name = "Entity action conversion tests",
) {
    val identifier = EntityIdentifier("entity.test")

    val conversions = mapOf<Entity.Action, EntityActionRequest>(
        Brightness.SetBrightness(
            entity = identifier,
            brightness = 50.percent,
        ) to EntityActionRequest.SetBrightness(
            entity = identifier.value,
            brightness = 50.0,
        ),

        ChildLock.Toggle.On(
            entity = identifier,
        ) to EntityActionRequest.EnableChildLock(
            entity = identifier.value,
        ),

        ChildLock.Toggle.Off(
            entity = identifier,
        ) to EntityActionRequest.DisableChildLock(
            entity = identifier.value,
        ),

        Movement.Move.Open(
            entity = identifier,
        ) to EntityActionRequest.Open(
            entity = identifier.value,
        ),

        Movement.Move.Close(
            entity = identifier,
        ) to EntityActionRequest.Close(
            entity = identifier.value,
        ),

        Movement.Move.Stop(
            entity = identifier,
        ) to EntityActionRequest.Stop(
            entity = identifier.value,
        ),

        OnOff.Toggle.On(
            entity = identifier,
        ) to EntityActionRequest.TurnOn(
            entity = identifier.value,
        ),

        OnOff.Toggle.Off(
            entity = identifier,
        ) to EntityActionRequest.TurnOff(
            entity = identifier.value,
        ),

        ScheduledMode.Toggle.On(
            entity = identifier,
        ) to EntityActionRequest.EnableScheduledMode(
            entity = identifier.value,
        ),

        ScheduledMode.Toggle.Off(
            entity = identifier,
        ) to EntityActionRequest.DisableScheduledMode(
            entity = identifier.value,
        ),

        TargetTemperature.SetTargetTemperature(
            entity = identifier,
            temperature = 21.5.celsius,
        ) to EntityActionRequest.SetTargetTemperature(
            entity = identifier.value,
            temperature = 21.5,
        ),

        WindowDetection.Toggle.On(
            entity = identifier,
        ) to EntityActionRequest.EnableWindowDetection(
            entity = identifier.value,
        ),

        WindowDetection.Toggle.Off(
            entity = identifier,
        ) to EntityActionRequest.DisableWindowDetection(
            entity = identifier.value,
        ),
    )

    testSuite(
        name = "Converting an entity action into its entity action request",
    ) {
        conversions.forEach { (action, request) ->
            test(name = "Converting entity action into '${request::class.simpleName}' should result in the expected request") {
                expectThat(EntityActionApiMapper.invoke(source = action))
                    .isEqualTo(request)
            }
        }
    }

    testSuite(
        name = "Converting an entity action request into its entity action",
    ) {
        conversions.forEach { (action, request) ->
            test(name = "Converting entity action request '${request::class.simpleName}' should result in the expected action") {
                expectThat(EntityActionDomainMapper.invoke(source = request))
                    .isEqualTo(action)
            }
        }
    }

    testSuite(
        name = "Converting an entity action into JSON and back",
    ) {
        conversions.forEach { (action, request) ->
            test(name = "Converting entity action '${request::class.simpleName}' into JSON and back should preserve the action") {
                val mapped = requireNotNull(
                    EntityActionApiMapper.invoke(source = action),
                )

                val serialized = Json.encodeToString<EntityActionRequest>(
                    value = mapped,
                )

                val deserialized = Json.decodeFromString<EntityActionRequest>(
                    string = serialized,
                )

                expectThat(deserialized)
                    .isEqualTo(request)

                val converted = EntityActionDomainMapper.invoke(
                    source = deserialized,
                )

                expectThat(converted)
                    .isEqualTo(action)
            }
        }
    }
}
