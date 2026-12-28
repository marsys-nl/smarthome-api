package network.marsys.smarthome.api.mappers

import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.unit.Quantity

fun interface Mapper<in S, out T> {
    operator fun invoke(source: S): T
}

interface ContextAwareMapper<S, T> {
    operator fun invoke(source: S, context: Capability.Context = Capability.Context.Empty): T
}

object QuantityCapabilityApiMapper : Mapper<Capability<out Quantity<*>, *>, Double> {
    override fun invoke(source: Capability<out Quantity<*>, *>): Double =
        QuantityApiMapper.invoke(source = source.current)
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
