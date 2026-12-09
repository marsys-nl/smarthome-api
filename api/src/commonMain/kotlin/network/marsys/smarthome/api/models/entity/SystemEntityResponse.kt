package network.marsys.smarthome.api.models.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import network.marsys.smarthome.api.models.capability.CapabilityValue
import kotlin.time.Instant

@Serializable
@SerialName("system")
data class SystemEntityResponse(
    override val identifier: String,
    override val naming: EntityResponse.Naming,
    override val state: State? = null,
) : EntityResponse {
    @Serializable
    data class State(
        val host: Host,
        val processor: Processor,
        val memory: Memory,
        val startedAt: StartedAt,
    ) : EntityResponse.State

    @Serializable
    data class Host(
        val device: Device,
        @SerialName("os")
        val operatingSystem: OperatingSystem,
    )

    @Serializable
    data class Device(
        val manufacturer: String,
        val model: String,
        val architecture: String,
        val physicalCores: Int,
        val logicalCores: Int,
    )

    @Serializable
    data class OperatingSystem(
        val description: String,
        val family: String,
        val version: String? = null,
        val bitness: Int,
    )

    @Serializable
    data class Processor(
        val load: CapabilityValue.Simple<Double>,
        val temperature: CapabilityValue.Simple<Double>? = null,
    )

    @Serializable
    data class Memory(
        val total: CapabilityValue.Simple<Double>,
        val available: CapabilityValue.Simple<Double>,
        val swap: Swap,
    )

    @Serializable
    data class Swap(
        val total: CapabilityValue.Simple<Double>,
        val available: CapabilityValue.Simple<Double>,
    )

    @Serializable
    data class StartedAt(
        val host: Instant,
        val application: Instant,
    )
}
