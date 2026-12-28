package network.marsys.smarthome.api.mappers

import network.marsys.smarthome.domain.unit.Celsius
import network.marsys.smarthome.domain.unit.Quantity
import network.marsys.smarthome.domain.unit.Temperature

object QuantityApiMapper : Mapper<Quantity<*>, Double> {
    override fun invoke(source: Quantity<*>): Double =
        when (val unit = source.unit) {
            Celsius -> source.value
            is Temperature -> Celsius.fromBaseUnit(unit.toBaseUnit(source.value))
            else -> unit.toBaseUnit(source.value)
        }
}
