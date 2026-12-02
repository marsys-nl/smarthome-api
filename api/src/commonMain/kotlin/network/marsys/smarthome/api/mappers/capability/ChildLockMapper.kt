package network.marsys.smarthome.api.mappers.capability

import network.marsys.smarthome.api.mappers.ContextAwareMapper
import network.marsys.smarthome.api.mappers.Mapper
import network.marsys.smarthome.domain.capability.Capability
import network.marsys.smarthome.domain.capability.ChildLock

object ChildLockApiMapper : Mapper<ChildLock, Boolean> {
    override fun invoke(source: ChildLock) = source.current
}

object ChildLockDomainMapper : ContextAwareMapper<Boolean, ChildLock> {
    override fun invoke(source: Boolean, context: Capability.Context) =
        ChildLock(
            current = source,
            context = context,
        )
}
