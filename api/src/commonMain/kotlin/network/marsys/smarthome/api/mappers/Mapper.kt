package network.marsys.smarthome.api.mappers

import network.marsys.smarthome.domain.capability.Capability

fun interface Mapper<S, T> {
    operator fun invoke(source: S): T
}

interface ContextAwareMapper<S, T> {
    operator fun invoke(source: S, context: Capability.Context = Capability.Context.Empty): T
}

interface CapabilityDomainMapper<T : Any, C : Capability<*, *>> : ContextAwareMapper<T, C> {
    val defaultControl: Capability.Control
        get() = Capability.Control.Controllable

    operator fun invoke(
        source: T,
        context: Capability.Context,
        control: Capability.Control,
    ): C

    override fun invoke(source: T, context: Capability.Context): C =
        invoke(
            source = source,
            context = context,
            control = defaultControl,
        )
}
