package network.marsys.smarthome.api.mappers

import network.marsys.smarthome.api.mappers.capability.CapabilityApiMapper
import network.marsys.smarthome.api.mappers.capability.CapabilityDomainMapper
import network.marsys.smarthome.api.models.platform.PlatformEventMessage
import network.marsys.smarthome.domain.entity.EntityIdentifier
import network.marsys.smarthome.domain.platform.PlatformEvent
import kotlin.time.Instant

object PlatformEventApiMapper : Mapper<PlatformEvent, PlatformEventMessage> {
    override fun invoke(source: PlatformEvent): PlatformEventMessage =
        when (source) {
            is PlatformEvent.CapabilityUpdated -> CapabilityUpdatedApiMapper.invoke(source)
            is PlatformEvent.EntityUpdated -> EntityUpdatedApiMapper.invoke(source)
        }
}

object PlatformEventDomainMapper : Mapper<PlatformEventMessage, PlatformEvent> {
    override fun invoke(source: PlatformEventMessage): PlatformEvent =
        when (source) {
            is PlatformEventMessage.CapabilityUpdated -> CapabilityUpdatedDomainMapper.invoke(source)
            is PlatformEventMessage.EntityUpdated -> EntityUpdatedDomainMapper.invoke(source)
        }
}

private object CapabilityUpdatedApiMapper :
    Mapper<PlatformEvent.CapabilityUpdated, PlatformEventMessage.CapabilityUpdated> {
    override fun invoke(source: PlatformEvent.CapabilityUpdated): PlatformEventMessage.CapabilityUpdated =
        PlatformEventMessage.CapabilityUpdated(
            identifier = source.identifier.value,
            capability = CapabilityApiMapper.invoke(source = source.capability),
            occurredAt = source.occurredAt.toString(),
        )
}

private object CapabilityUpdatedDomainMapper :
    Mapper<PlatformEventMessage.CapabilityUpdated, PlatformEvent.CapabilityUpdated> {
    override fun invoke(source: PlatformEventMessage.CapabilityUpdated): PlatformEvent.CapabilityUpdated =
        PlatformEvent.CapabilityUpdated(
            identifier = EntityIdentifier(source.identifier),
            capability = CapabilityDomainMapper.invoke(source = source.capability),
            occurredAt = Instant.parse(source.occurredAt),
        )
}

private object EntityUpdatedApiMapper : Mapper<PlatformEvent.EntityUpdated, PlatformEventMessage.EntityUpdated> {
    override fun invoke(source: PlatformEvent.EntityUpdated): PlatformEventMessage.EntityUpdated =
        PlatformEventMessage.EntityUpdated(
            entity = EntityApiMapper.invoke(source = source.entity),
            occurredAt = source.occurredAt.toString(),
        )
}

private object EntityUpdatedDomainMapper : Mapper<PlatformEventMessage.EntityUpdated, PlatformEvent.EntityUpdated> {
    override fun invoke(source: PlatformEventMessage.EntityUpdated): PlatformEvent.EntityUpdated =
        PlatformEvent.EntityUpdated(
            entity = EntityDomainMapper.invoke(source = source.entity),
            occurredAt = Instant.parse(source.occurredAt),
        )
}
