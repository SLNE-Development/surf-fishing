package dev.slne.surf.fishing.condition.conditions

import dev.slne.surf.fishing.condition.FishableCondition
import dev.slne.surf.fishing.condition.FishableConditionClass
import dev.slne.surf.fishing.utils.Temperature
import org.bukkit.Location

class TemperatureCondition : FishableCondition<Temperature>("Temperatur") {
    override fun isMet(location: Location): Boolean {
        val temperature = Temperature.fromLocation(location)

        return predicate(temperature)
    }

    companion object : FishableConditionClass<Temperature, TemperatureCondition>({
        TemperatureCondition()
    })
}