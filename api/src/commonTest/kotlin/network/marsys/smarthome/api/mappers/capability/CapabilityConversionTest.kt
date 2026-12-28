package network.marsys.smarthome.api.mappers.capability

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.assertions.isEqualTo
import kotlinx.serialization.json.Json
import network.marsys.smarthome.api.models.platform.CapabilityMessage
import network.marsys.smarthome.api.models.platform.ContextElementMessage
import network.marsys.smarthome.api.models.platform.ContextMessage
import network.marsys.smarthome.domain.capability.Brightness
import network.marsys.smarthome.domain.capability.ChildLock
import network.marsys.smarthome.domain.capability.MeasureDataSize
import network.marsys.smarthome.domain.capability.MeasureEnergy
import network.marsys.smarthome.domain.capability.MeasureLoad
import network.marsys.smarthome.domain.capability.MeasurePower
import network.marsys.smarthome.domain.capability.MeasureTemperature
import network.marsys.smarthome.domain.capability.Movement
import network.marsys.smarthome.domain.capability.OnOff
import network.marsys.smarthome.domain.capability.Opened
import network.marsys.smarthome.domain.capability.Position
import network.marsys.smarthome.domain.capability.ScheduledMode
import network.marsys.smarthome.domain.capability.TargetTemperature
import network.marsys.smarthome.domain.capability.ThermostatMode
import network.marsys.smarthome.domain.capability.ThermostatStatus
import network.marsys.smarthome.domain.capability.WindowDetection
import network.marsys.smarthome.domain.entity.System.MemoryType
import network.marsys.smarthome.domain.unit.Kelvin
import network.marsys.smarthome.domain.unit.celsius
import network.marsys.smarthome.domain.unit.gigabytes
import network.marsys.smarthome.domain.unit.joules
import network.marsys.smarthome.domain.unit.kilowatts
import network.marsys.smarthome.domain.unit.percent

val CapabilityConversionTest by testSuite(
    name = "Capability conversion tests",
) {
    val conversions = mapOf(
        Brightness(current = 50.percent) to
            CapabilityMessage.DoubleValue(
                type = "brightness",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = 50.0,
            ),

        ChildLock(current = true) to
            CapabilityMessage.BooleanValue(
                type = "childLock",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = true,
            ),

        MeasureDataSize(current = 10.gigabytes, context = MemoryType.Available) to
            CapabilityMessage.DoubleValue(
                type = "measureDataSize",
                context = ContextMessage(
                    elements = listOf(ContextElementMessage.MemoryType.Available),
                ),
                current = 1.0E10,
            ),

        MeasureEnergy(current = 90_000.joules) to
            CapabilityMessage.DoubleValue(
                type = "measureEnergy",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = 90_000.0,
            ),

        MeasureLoad(current = 10.percent) to
            CapabilityMessage.DoubleValue(
                type = "measureLoad",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = 10.0,
            ),

        MeasurePower(current = 2.5.kilowatts) to
            CapabilityMessage.DoubleValue(
                type = "measurePower",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = 2_500.0,
            ),

        MeasureTemperature(current = 21.celsius) to
            CapabilityMessage.DoubleValue(
                type = "measureTemperature",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = 21.0,
            ),

        Movement(current = Movement.Direction.Idle) to
            CapabilityMessage.EnumValue(
                type = "movement",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = "Idle",
            ),

        OnOff(current = true) to
            CapabilityMessage.BooleanValue(
                type = "onOff",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = true,
            ),

        Opened(current = true) to
            CapabilityMessage.BooleanValue(
                type = "opened",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = true,
            ),

        Position(current = 75.percent) to
            CapabilityMessage.DoubleValue(
                type = "position",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = 75.0,
            ),

        ScheduledMode(current = false) to
            CapabilityMessage.BooleanValue(
                type = "scheduledMode",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = false,
            ),

        TargetTemperature(current = 21.celsius) to
            CapabilityMessage.DoubleValue(
                type = "targetTemperature",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = 21.0,
            ),

        ThermostatMode(current = ThermostatMode.Mode.Heat) to
            CapabilityMessage.EnumValue(
                type = "thermostatMode",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = "Heat",
            ),

        ThermostatStatus(current = ThermostatStatus.Status.Off) to
            CapabilityMessage.EnumValue(
                type = "thermostatStatus",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = "Off",
            ),

        WindowDetection(current = false) to
            CapabilityMessage.BooleanValue(
                type = "windowDetection",
                context = ContextMessage(
                    elements = emptyList(),
                ),
                current = false,
            ),
    )

    testSuite(
        name = "Converting a capability into its capability message",
    ) {
        conversions.forEach { (capability, message) ->
            test(name = "Converting capability '${capability::class.simpleName}' should result in the expected message") {
                expectThat(CapabilityApiMapper.invoke(source = capability))
                    .isEqualTo(message)
            }
        }
    }

    testSuite(
        name = "Converting a capability message into its capability",
    ) {
        conversions.forEach { (capability, message) ->
            test(name = "Converting capability message '${message.type}' should result in the expected capability") {
                expectThat(CapabilityDomainMapper.invoke(source = message))
                    .isEqualTo(capability)
            }
        }
    }

    testSuite(
        name = "Converting a capability into JSON and back",
    ) {
        conversions.forEach { (capability, _) ->
            test(name = "Converting capability '${capability::class.simpleName}' into JSON and back should preserve the capability") {
                val message = CapabilityApiMapper.invoke(
                    source = capability,
                )

                val serialized = Json.encodeToString<CapabilityMessage>(
                    value = message,
                )

                val deserialized = Json.decodeFromString<CapabilityMessage>(
                    string = serialized,
                )

                val converted = CapabilityDomainMapper.invoke(
                    source = deserialized,
                )

                expectThat(converted)
                    .isEqualTo(capability)
            }
        }
    }
}
