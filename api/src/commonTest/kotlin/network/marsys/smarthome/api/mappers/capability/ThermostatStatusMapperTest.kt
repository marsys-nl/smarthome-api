package network.marsys.smarthome.api.mappers.capability

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.assertions.isA
import dev.nmarsman.expect.assertions.isEqualTo
import network.marsys.smarthome.api.models.entity.ThermostatEntityResponse
import network.marsys.smarthome.domain.capability.ThermostatMode
import network.marsys.smarthome.domain.capability.ThermostatMode.Mode.Auto
import network.marsys.smarthome.domain.capability.ThermostatStatus

val ThermostatStatusMapperTest by testSuite(
    name = "Thermostat status capability mapper tests",
) {
    testSuite(
        name = "Map thermostat status to API model",
    ) {
        mapOf(
            ThermostatStatus.Status.Idle to ThermostatEntityResponse.Status.Idle,
            ThermostatStatus.Status.Heating to ThermostatEntityResponse.Status.Heating,
            ThermostatStatus.Status.Cooling to ThermostatEntityResponse.Status.Cooling,
            ThermostatStatus.Status.Off to ThermostatEntityResponse.Status.Off,
        ).forEach { (source, expected) ->
            test(name = "Mapping succeeds when thermostat status is present") {
                val source = ThermostatStatus(current = source)

                expectThat(ThermostatStatusApiMapper.invoke(source))
                    .isEqualTo(expected)
            }
        }
    }

    testSuite(
        name = "Map API model to thermostat status",
    ) {
        mapOf(
            ThermostatStatus.Status.Idle to ThermostatEntityResponse.Status.Idle,
            ThermostatStatus.Status.Heating to ThermostatEntityResponse.Status.Heating,
            ThermostatStatus.Status.Cooling to ThermostatEntityResponse.Status.Cooling,
            ThermostatStatus.Status.Off to ThermostatEntityResponse.Status.Off,
        ).forEach { (expected, source) ->
            test(name = "Mapping succeeds when value is present") {
                expectThat(ThermostatStatusDomainMapper.invoke(source))
                    .isA<ThermostatStatus>()
                    .get(ThermostatStatus::current)
                    .isEqualTo(expected)
            }
        }

        test(name = "Mapping succeeds when value is present") {
            val source = ThermostatEntityResponse.Status.Heating

            expectThat(ThermostatStatusDomainMapper.invoke(source))
                .isA<ThermostatStatus>()
                .get(ThermostatStatus::current)
                .isEqualTo(ThermostatStatus.Status.Heating)
        }
    }
}
