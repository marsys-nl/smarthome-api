package network.marsys.smarthome.api.mappers

import de.infix.testBalloon.framework.core.testSuite
import dev.nmarsman.expect.api.expectThat
import dev.nmarsman.expect.assertions.isA
import dev.nmarsman.expect.assertions.isEqualTo
import network.marsys.smarthome.api.models.entity.EntityResponse
import network.marsys.smarthome.api.models.entity.LightEntityResponse
import network.marsys.smarthome.api.models.platform.CapabilityMessage
import network.marsys.smarthome.api.models.platform.ContextMessage
import network.marsys.smarthome.api.models.platform.PlatformEventMessage
import network.marsys.smarthome.domain.capability.OnOff
import network.marsys.smarthome.domain.entity.EntityIdentifier
import network.marsys.smarthome.domain.entity.Light
import network.marsys.smarthome.domain.entity.naming
import network.marsys.smarthome.domain.platform.PlatformEvent
import kotlin.time.Instant

val PlatformEventMapperTest by testSuite(
    name = "Platform event mapper tests",
) {
    test(name = "Mapping a capability updated event to a platform event message succeeds") {
        val event = PlatformEvent.CapabilityUpdated(
            identifier = EntityIdentifier(value = "light.living-room"),
            capability = OnOff(current = true),
            occurredAt = Instant.parse("2024-06-01T12:00:00Z"),
        )

        expectThat(PlatformEventApiMapper.invoke(source = event))
            .isA<PlatformEventMessage.CapabilityUpdated>()
            .with(PlatformEventMessage.CapabilityUpdated::identifier) { isEqualTo(event.identifier.value) }
    }

    test(name = "Mapping a capability updated platform event message to a capability updated event succeeds") {
        val event = PlatformEventMessage.CapabilityUpdated(
            identifier = "light.living-room",
            capability = CapabilityMessage.BooleanValue(
                type = "onOff",
                context = ContextMessage(elements = emptyList()),
                current = true,
            ),
            occurredAt = "2024-06-01T12:00:00Z",
        )

        expectThat(PlatformEventDomainMapper.invoke(source = event))
            .isA<PlatformEvent.CapabilityUpdated>()
    }

    test(name = "Mapping an entity updated event to a platform event message succeeds") {
        val event = PlatformEvent.EntityUpdated(
            entity = Light(
                identifier = EntityIdentifier(value = "light.living-room"),
                naming = Light.naming(),
            ),
            occurredAt = Instant.parse("2024-06-01T12:00:00Z"),
        )

        expectThat(PlatformEventApiMapper.invoke(source = event))
            .isA<PlatformEventMessage.EntityUpdated>()
            .with(PlatformEventMessage.EntityUpdated::entity) { isA<LightEntityResponse>() }
    }

    test(name = "Mapping an entity updated platform event message to an entity updated event succeeds") {
        val event = PlatformEventMessage.EntityUpdated(
            entity = LightEntityResponse(
                identifier = "light.living-room",
                naming = EntityResponse.Naming(
                    key = "light",
                ),
            ),
            occurredAt = "2024-06-01T12:00:00Z",
        )

        expectThat(PlatformEventDomainMapper.invoke(source = event))
            .isA<PlatformEvent.EntityUpdated>()
    }
}
