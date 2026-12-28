package network.marsys.smarthome.api.mappers.capability

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.assertions.isA
import dev.nmarsman.expect.assertions.isEqualTo
import dev.nmarsman.expect.assertions.isNull
import network.marsys.smarthome.api.helper.readOnly
import network.marsys.smarthome.api.mappers.QuantityCapabilityApiMapper
import network.marsys.smarthome.api.models.capability.CapabilityOrigin
import network.marsys.smarthome.domain.capability.Brightness
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.Capability.Companion.optional
import network.marsys.smarthome.domain.capability.Capability.Companion.required
import network.marsys.smarthome.domain.capability.OnOff
import network.marsys.smarthome.domain.unit.percent

val CapabilityConstraintMapperTest by testSuite(
    name = "Capability constraint mapper tests",
) {
    testSuite(
        name = "Map capability constraints to API model",
    ) {
        test(name = "Mapping a required capability to the API should preserve its metadata") {
            val source = Capability.Required(
                value = OnOff(
                    current = true,
                    control = Capability.Control.ReadOnly,
                ),
                origin = Capability.Origin.Computed,
            )

            expectThat(
                CapabilityConstraintApiMapper.invoke(
                    source = source,
                    mapper = OnOffApiMapper,
                ),
            ).isEqualTo(
                readOnly(
                    current = true,
                    origin = CapabilityOrigin.Computed,
                ),
            )
        }

        test(name = "Mapping an available capability to the API should preserve its metadata") {
            val source = Capability.Available(
                value = Brightness(
                    current = 75.percent,
                    control = Capability.Control.ReadOnly,
                ),
                origin = Capability.Origin.Computed,
            )

            expectThat(
                CapabilityConstraintApiMapper.invoke(
                    source = source,
                    mapper = QuantityCapabilityApiMapper,
                ),
            ).isEqualTo(
                readOnly(
                    current = 75.0,
                    origin = CapabilityOrigin.Computed,
                ),
            )
        }

        test(name = "Mapping succeeds with missing optional capability") {
            val source: Capability.Optional<Brightness> = optional(null)

            expectThat(CapabilityConstraintApiMapper.invoke(source, mapper = QuantityCapabilityApiMapper))
                .isNull()
        }
    }

    testSuite(
        name = "Map API model to capability constraints",
    ) {
        test(name = "Mapping a required capability to the domain should preserve its metadata") {
            val source = readOnly(
                current = true,
                origin = CapabilityOrigin.Computed,
            )

            expectThat(
                CapabilityConstraintDomainMapper.required(
                    source = source,
                    mapper = OnOffDomainMapper,
                ),
            ).isEqualTo(
                Capability.Required(
                    value = OnOff(
                        current = true,
                        control = Capability.Control.ReadOnly,
                    ),
                    origin = Capability.Origin.Computed,
                ),
            )
        }

        test(name = "Mapping an available capability to the domain should preserve its metadata") {
            val source = readOnly(
                current = 75.0,
                origin = CapabilityOrigin.Computed,
            )

            expectThat(
                CapabilityConstraintDomainMapper.optional(
                    source = source,
                    mapper = BrightnessDomainMapper,
                ),
            ).isEqualTo(
                Capability.Available(
                    value = Brightness(
                        current = 75.percent,
                        control = Capability.Control.ReadOnly,
                    ),
                    origin = Capability.Origin.Computed,
                ),
            )
        }

        test(name = "Mapping succeeds when capability is optional and missing") {
            val source = null

            expectThat(CapabilityConstraintDomainMapper.optional(source, mapper = BrightnessDomainMapper))
                .isA<Capability.Unsupported>()
        }
    }
}
