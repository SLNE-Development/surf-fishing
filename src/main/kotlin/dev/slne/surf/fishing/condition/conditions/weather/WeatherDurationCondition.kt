package dev.slne.surf.fishing.condition.conditions.weather

import dev.slne.surf.fishing.condition.FishableCondition
import dev.slne.surf.fishing.condition.FishableConditionClass
import dev.slne.surf.fishing.utils.WeatherType
import org.bukkit.Location

class WeatherDurationCondition : FishableCondition<Int>("Wetterdauer") {
    override fun isMet(location: Location): Boolean {
        val world = location.world
        val weatherType = WeatherType.fromLocation(location)

        val length = when (weatherType) {
            WeatherType.CLEAR -> world.clearWeatherDuration
            WeatherType.RAIN -> world.weatherDuration
            WeatherType.THUNDER -> world.thunderDuration
        }

        return predicate(length)
    }

    companion object : FishableConditionClass<Int, WeatherDurationCondition>({
        WeatherDurationCondition()
    })
}