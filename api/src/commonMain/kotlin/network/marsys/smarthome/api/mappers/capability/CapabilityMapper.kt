package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.api.mappers.QuantityApiMapper
import network.marsys.smarthome.api.models.platform.CapabilityMessage
import network.marsys.smarthome.domain.capability.Brightness
import network.marsys.smarthome.domain.capability.Capability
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
import network.marsys.smarthome.domain.unit.Dimension
import network.marsys.smarthome.domain.unit.Quantity
import network.marsys.smarthome.domain.unit.Temperature
import network.marsys.smarthome.domain.unit.bytes
import network.marsys.smarthome.domain.unit.celsius
import network.marsys.smarthome.domain.unit.joules
import network.marsys.smarthome.domain.unit.kelvin
import network.marsys.smarthome.domain.unit.percent
import network.marsys.smarthome.domain.unit.watts

internal object CapabilityApiMapper : Mapper<Capability<*, *>, CapabilityMessage> {
    private val Capability<*, *>.mapped
        get() = when (this) {
            is Brightness -> "brightness"
            is ChildLock -> "childLock"
            is MeasureDataSize -> "measureDataSize"
            is MeasureEnergy -> "measureEnergy"
            is MeasureLoad -> "measureLoad"
            is MeasurePower -> "measurePower"
            is MeasureTemperature -> "measureTemperature"
            is Movement -> "movement"
            is OnOff -> "onOff"
            is Opened -> "opened"
            is Position -> "position"
            is ScheduledMode -> "scheduledMode"
            is TargetTemperature -> "targetTemperature"
            is ThermostatMode -> "thermostatMode"
            is ThermostatStatus -> "thermostatStatus"
            is WindowDetection -> "windowDetection"
        }

    override fun invoke(source: Capability<*, *>): CapabilityMessage =
        when (val current = source.current) {
            is Boolean -> CapabilityMessage.BooleanValue(
                type = source.mapped,
                context = CapabilityContextApiMapper.invoke(source = source.context),
                current = current,
            )

            is Quantity<*> -> CapabilityMessage.DoubleValue(
                type = source.mapped,
                context = CapabilityContextApiMapper.invoke(source = source.context),
                current = QuantityApiMapper.invoke(source = current),
            )

            else -> CapabilityMessage.EnumValue(
                type = source.mapped,
                context = CapabilityContextApiMapper.invoke(source = source.context),
                current = current.toString(),
            )
        }
}

internal object CapabilityDomainMapper : Mapper<CapabilityMessage, Capability<*, *>> {
    override fun invoke(source: CapabilityMessage): Capability<*, *> {
        val context = CapabilityContextDomainMapper.invoke(source = source.context)

        return when (source) {
            is CapabilityMessage.BooleanValue -> source.map(context = context)
            is CapabilityMessage.DoubleValue -> source.map(context = context)
            is CapabilityMessage.EnumValue -> source.map(context = context)
        }
    }

    private fun CapabilityMessage.BooleanValue.map(context: Capability.Context): Capability<*, *> =
        when (type) {
            "childLock" -> ChildLock(current = current, context = context)
            "onOff" -> OnOff(current = current, context = context)
            "opened" -> Opened(current = current, context = context)
            "scheduledMode" -> ScheduledMode(current = current, context = context)
            "windowDetection" -> WindowDetection(current = current, context = context)
            else -> throw IllegalArgumentException("Unknown capability type: '$type'")
        }

    private fun CapabilityMessage.DoubleValue.map(context: Capability.Context): Capability<*, *> =
        when (type) {
            "brightness" -> Brightness(current = current.percent, context = context)
            "measureDataSize" -> MeasureDataSize(current = current.bytes, context = context)
            "measureEnergy" -> MeasureEnergy(current = current.joules, context = context)
            "measureLoad" -> MeasureLoad(current = current.percent, context = context)
            "measurePower" -> MeasurePower(current = current.watts, context = context)
            "measureTemperature" -> MeasureTemperature(current = current.celsius, context = context)
            "position" -> Position(current = current.percent, context = context)
            "targetTemperature" -> TargetTemperature(current = current.celsius, context = context)
            else -> throw IllegalArgumentException("Unknown capability type: '$type'")
        }

    private fun CapabilityMessage.EnumValue.map(context: Capability.Context): Capability<*, *> =
        when (type) {
            "movement" -> Movement(current = Movement.Direction.valueOf(current), context = context)
            "thermostatMode" -> ThermostatMode(current = ThermostatMode.Mode.valueOf(current), context = context)
            "thermostatStatus" -> ThermostatStatus(current = thermostatStatusValueOf(current), context = context)
            else -> throw IllegalArgumentException("Unknown capability type: '$type'")
        }

    private fun thermostatStatusValueOf(value: String): ThermostatStatus.Status =
        when (value) {
            "Idle" -> ThermostatStatus.Status.Idle
            "Heating" -> ThermostatStatus.Status.Heating
            "Cooling" -> ThermostatStatus.Status.Cooling
            "Off" -> ThermostatStatus.Status.Off
            else -> throw IllegalArgumentException("Unknown thermostat status value: '$value'")
        }
}
