package network.marsys.smarthome.api.mappers

import network.marsys.smarthome.domain.capability.Capability

fun interface Mapper<S, T> {
    operator fun invoke(source: S): T
}

interface ContextAwareMapper<S, T> {
    operator fun invoke(source: S, context: Capability.Context = Capability.Context.Empty): T
}
