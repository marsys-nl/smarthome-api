package network.marsys.smarthome.api.mappers.entity

import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.api.mappers.QuantityCapabilityApiMapper
import network.marsys.smarthome.api.mappers.capability.CapabilityConstraintApiMapper
import network.marsys.smarthome.api.mappers.capability.CapabilityConstraintDomainMapper.optional
import network.marsys.smarthome.api.mappers.capability.CapabilityConstraintDomainMapper.required
import network.marsys.smarthome.api.mappers.capability.MovementApiMapper
import network.marsys.smarthome.api.mappers.capability.MovementDomainMapper
import network.marsys.smarthome.api.mappers.capability.OpenedApiMapper
import network.marsys.smarthome.api.mappers.capability.OpenedDomainMapper
import network.marsys.smarthome.api.mappers.capability.PositionDomainMapper
import network.marsys.smarthome.api.models.entity.CoverControlResponse
import network.marsys.smarthome.domain.entity.Cover

object CoverControlApiMapper : Mapper<Cover.Control, CoverControlResponse> {
    override fun invoke(source: Cover.Control) =
        CoverControlResponse(
            position = CapabilityConstraintApiMapper
                .invoke(
                    source = source.position,
                    mapper = QuantityCapabilityApiMapper,
                ),
            movement = CapabilityConstraintApiMapper.invoke(source = source.movement, mapper = MovementApiMapper),
            opened = CapabilityConstraintApiMapper.invoke(source = source.opened, mapper = OpenedApiMapper),
        )
}

object CoverControlDomainMapper : Mapper<CoverControlResponse, Cover.Control> {
    override fun invoke(source: CoverControlResponse): Cover.Control =
        Cover.Control(
            opened = required(source = source.opened, mapper = OpenedDomainMapper),
            position = optional(source = source.position, mapper = PositionDomainMapper),
            movement = optional(source = source.movement, mapper = MovementDomainMapper),
        )
}
