package network.marsys.smarthome.api.mappers.capability

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.assertions.isA
import dev.nmarsman.expect.assertions.isEqualTo
import network.marsys.smarthome.domain.capability.MeasureEnergy
import network.marsys.smarthome.domain.unit.joules
import network.marsys.smarthome.domain.unit.kilowattHours

val MeasureEnergyMapperTest by testSuite(
    name = "Measure energy capability mapper tests",
) {
    testSuite(
        name = "Map API model to measure energy",
    ) {
        test(name = "Mapping succeeds when value is present") {
            val source = 1.8e8

            expectThat(MeasureEnergyDomainMapper.invoke(source))
                .isA<MeasureEnergy>()
                .get(MeasureEnergy::current)
                .isEqualTo(1.8e8.joules)
        }
    }
}
