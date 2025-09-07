package dev.slne.surf.fishing.utils.weather

import org.bukkit.Location

enum class WeatherType {

    CLEAR,
    RAIN,
    THUNDER;

    companion object {
        fun fromLocation(location: Location): WeatherType {
            val world = location.world

            val hasStorm = world.hasStorm()
            val isThundering = world.isThundering

            return when {
                isThundering -> THUNDER
                hasStorm -> RAIN
                else -> CLEAR
            }
        }
    }

}