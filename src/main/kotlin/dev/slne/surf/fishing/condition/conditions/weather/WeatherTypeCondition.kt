package dev.slne.surf.fishing.condition.conditions.weather

import dev.slne.surf.fishing.condition.FishableCondition
import dev.slne.surf.fishing.condition.FishableConditionClass
import dev.slne.surf.fishing.utils.WeatherType
import org.bukkit.Location

class WeatherTypeCondition : FishableCondition<WeatherType>("Wettertyp") {
    override fun isMet(location: Location): Boolean {
        val weatherType = WeatherType.fromLocation(location)

        return predicate(weatherType)
    }

    companion object : FishableConditionClass<WeatherType, WeatherTypeCondition>({
        WeatherTypeCondition()
    })
}