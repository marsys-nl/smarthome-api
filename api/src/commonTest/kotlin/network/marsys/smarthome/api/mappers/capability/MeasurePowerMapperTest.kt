package network.marsys.smarthome.api.mappers.capability

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.assertions.isA
import dev.nmarsman.expect.assertions.isEqualTo
import network.marsys.smarthome.domain.capability.MeasurePower
import network.marsys.smarthome.domain.unit.kilowatts

val MeasurePowerMapperTest by testSuite(
    name = "Measure power capability mapper tests",
) {
    testSuite(
        name = "Map API model to measure power",
    ) {
        test(name = "Mapping succeeds when value is present") {
            val source = 50000.0

            expectThat(MeasurePowerDomainMapper.invoke(source))
                .isA<MeasurePower>()
                .get(MeasurePower::current)
                .isEqualTo(50.0.kilowatts)
        }
    }
}
