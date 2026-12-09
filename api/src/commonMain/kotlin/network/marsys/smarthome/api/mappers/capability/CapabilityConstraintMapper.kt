package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.CapabilityDomainMapper
import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.api.models.capability.CapabilityValue
import network.marsys.smarthome.domain.capability.Capability

object CapabilityConstraintApiMapper {
    operator fun <C : Capability<*, *>, T : Any> invoke(
        source: Capability.Required<C>,
        mapper: Mapper<C, T>,
    ): CapabilityValue.Simple<T> = map(source = source, mapper = mapper)

    operator fun <C : Capability<*, *>, T : Any> invoke(
        source: Capability.Optional<C>,
        mapper: Mapper<C, T>,
    ): CapabilityValue.Simple<T>? = when (source) {
        is Capability.Available -> map(source = source, mapper = mapper)
        Capability.Unsupported -> null
    }

    private fun <C : Capability<*, *>, T : Any> map(
        source: Capability.Present<C>,
        mapper: Mapper<C, T>,
    ): CapabilityValue.Simple<T> =
        CapabilityValue.Simple(
            current = mapper.invoke(source.value),
            origin = CapabilityOriginApiMapper.invoke(source.origin),
            control = CapabilityControlApiMapper.invoke(source.control),
        )
}

object CapabilityConstraintDomainMapper {
    fun <C : Capability<*, *>, T : Any> required(
        source: CapabilityValue.Simple<T>,
        mapper: CapabilityDomainMapper<T, C>,
        context: Capability.Context = Capability.Context.Empty,
    ): Capability.Required<C> = Capability.Required(
        value = map(
            source = source,
            mapper = mapper,
            context = context,
        ),
        origin = CapabilityOriginDomainMapper.invoke(source.origin),
    )

    fun <C : Capability<*, *>, T : Any> optional(
        source: CapabilityValue.Simple<T>?,
        mapper: CapabilityDomainMapper<T, C>,
        context: Capability.Context = Capability.Context.Empty,
    ): Capability.Optional<C> = when (source) {
        null -> Capability.Unsupported

        else -> Capability.Available(
            value = map(
                source = source,
                mapper = mapper,
                context = context,
            ),
            origin = CapabilityOriginDomainMapper.invoke(source.origin),
        )
    }

    private fun <C : Capability<*, *>, T : Any> map(
        source: CapabilityValue.Simple<T>,
        mapper: CapabilityDomainMapper<T, C>,
        context: Capability.Context,
    ): C = mapper.invoke(
        source = source.current,
        context = context,
        control = CapabilityControlDomainMapper.invoke(source.control),
    )
}
