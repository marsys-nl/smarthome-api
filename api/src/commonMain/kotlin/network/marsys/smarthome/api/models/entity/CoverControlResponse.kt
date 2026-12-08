package network.marsys.smarthome.api.models.entity

import kotlinx.serialization.Serializable

@Serializable
data class CoverControlResponse(
    val opened: Boolean,
    val movement: String? = null,
    val position: Double? = null,
)
