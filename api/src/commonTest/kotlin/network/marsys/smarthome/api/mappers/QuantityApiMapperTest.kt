package network.marsys.smarthome.api.mappers

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.assertions.isA
import dev.nmarsman.expect.assertions.isEqualTo
import network.marsys.smarthome.api.mappers.capability.CapabilityApiMapper
import network.marsys.smarthome.api.mappers.capability.MeasureTemperatureApiMapper
import network.marsys.smarthome.api.models.platform.CapabilityMessage
import network.marsys.smarthome.domain.capability.MeasureTemperature
import network.marsys.smarthome.domain.unit.kelvin

val QuantityApiMapperTest by testSuite(
    name = "Quantity API mapper tests",
) {
    test(name = "Synchronisation and capability updates should report temperature in Celsius") {
        val source = MeasureTemperature(current = 294.15.kelvin)

        expectThat(MeasureTemperatureApiMapper.invoke(source = source))
            .isEqualTo(21.0)

        expectThat(CapabilityApiMapper.invoke(source = source))
            .isA<CapabilityMessage.DoubleValue>()
            .get(CapabilityMessage.DoubleValue::current)
            .isEqualTo(21.0)
    }
}
