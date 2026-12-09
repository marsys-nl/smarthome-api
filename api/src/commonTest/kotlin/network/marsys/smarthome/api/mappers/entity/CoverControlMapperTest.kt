package network.marsys.smarthome.api.mappers.entity

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.api.expectThrows
import dev.nmarsman.expect.assertions.hasMessage
import dev.nmarsman.expect.assertions.isA
import dev.nmarsman.expect.assertions.isEqualTo
import dev.nmarsman.expect.assertions.isNull
import dev.nmarsman.expect.assertions.isTrue
import network.marsys.smarthome.api.helper.controllable
import network.marsys.smarthome.api.helper.readOnly
import network.marsys.smarthome.api.models.entity.CoverControlResponse
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.Capability.Companion.optional
import network.marsys.smarthome.domain.capability.Capability.Companion.required
import network.marsys.smarthome.domain.capability.Movement
import network.marsys.smarthome.domain.capability.Movement.Direction.Idle
import network.marsys.smarthome.domain.capability.Opened
import network.marsys.smarthome.domain.capability.Position
import network.marsys.smarthome.domain.entity.Cover
import network.marsys.smarthome.domain.unit.percent

val CoverControlMapperTest by testSuite(
    name = "Cover control mapper tests",
) {
    testSuite(
        name = "Map cover control to API model",
    ) {
        test(name = "Mapping cover control with position succeeds - all capabilities present") {
            val source = Cover.Control(
                opened = required(Opened(current = true)),
                position = optional(Position(current = 50.percent)),
                movement = optional(Movement(current = Idle)),
            )

            expectThat(CoverControlApiMapper.invoke(source))
                .with(CoverControlResponse::movement) { isEqualTo(controllable(Idle.name)) }
                .with(CoverControlResponse::opened) { isEqualTo(readOnly(true)) }
                .with(CoverControlResponse::position) { isEqualTo(readOnly(50.0)) }
        }

        test(name = "Mapping cover control with position succeeds - only required capabilities present") {
            val source = Cover.Control(
                opened = required(Opened(current = true)),
                position = optional(Position(current = 50.percent)),
                movement = optional(null),
            )

            expectThat(CoverControlApiMapper.invoke(source))
                .with(CoverControlResponse::movement) { isNull() }
                .with(CoverControlResponse::opened) { isEqualTo(readOnly(true)) }
                .with(CoverControlResponse::position) { isEqualTo(readOnly(50.0)) }
        }

        test(name = "Mapping cover control without position succeeds - all capabilities present") {
            val source = Cover.Control(
                opened = required(Opened(current = true)),
                movement = optional(Movement(current = Idle)),
            )

            expectThat(CoverControlApiMapper.invoke(source))
                .with(CoverControlResponse::movement) { isEqualTo(controllable(Idle.name)) }
                .with(CoverControlResponse::opened) { isEqualTo(readOnly(true)) }
                .with(CoverControlResponse::position) { isNull() }
        }

        test(name = "Mapping cover control without position succeeds - only required capabilities present") {
            val source = Cover.Control(
                opened = required(Opened(current = true)),
                movement = optional(null),
            )

            expectThat(CoverControlApiMapper.invoke(source))
                .with(CoverControlResponse::movement) { isNull() }
                .with(CoverControlResponse::opened) { isEqualTo(readOnly(true)) }
                .with(CoverControlResponse::position) { isNull() }
        }
    }

    testSuite(
        name = "Map API model to cover control",
    ) {
        test(name = "Mapping cover control with position succeeds - all capabilities present") {
            val source = CoverControlResponse(
                opened = readOnly(true),
                movement = controllable(Idle.name),
                position = controllable(50.0),
            )

            expectThat(CoverControlDomainMapper.invoke(source))
                .isA<Cover.Control>()
                .with(Cover.Control::opened) { isA<Capability.Required<*>>() }
                .with(Cover.Control::movement) { isA<Capability.Available<*>>() }
                .with(Cover.Control::position) { isA<Capability.Available<*>>() }
        }

        test(name = "Mapping cover control with position succeeds - only required capabilities present") {
            val source = CoverControlResponse(
                opened = readOnly(true),
                movement = null,
                position = readOnly(50.0),
            )

            expectThat(CoverControlDomainMapper.invoke(source))
                .isA<Cover.Control>()
                .with(Cover.Control::opened) { isA<Capability.Required<*>>() }
                .with(Cover.Control::movement) { isA<Capability.Unsupported>() }
                .with(Cover.Control::position) { isA<Capability.Available<*>>() }
        }

        test(name = "Mapping cover control without position succeeds - all capabilities present") {
            val source = CoverControlResponse(
                movement = controllable(Idle.name),
                opened = readOnly(true),
                position = null,
            )

            expectThat(CoverControlDomainMapper.invoke(source))
                .isA<Cover.Control>()
                .with(Cover.Control::opened) { isA<Capability.Required<*>>() }
                .with(Cover.Control::movement) { isA<Capability.Available<*>>() }
                .with(Cover.Control::position) { isA<Capability.Unsupported>() }
        }

        test(name = "Mapping cover control without position succeeds - only required capabilities present") {
            val source = CoverControlResponse(
                movement = null,
                opened = readOnly(true),
                position = null,
            )

            expectThat(CoverControlDomainMapper.invoke(source))
                .isA<Cover.Control>()
                .with(Cover.Control::opened) { isA<Capability.Required<*>>() }
                .with(Cover.Control::movement) { isA<Capability.Unsupported>() }
                .with(Cover.Control::position) { isA<Capability.Unsupported>() }
        }
    }
}
