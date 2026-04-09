package dev.slne.surf.fishing.utils

import org.bukkit.Location

enum class WeatherType(
    val displayName: String,
) {
    CLEAR("Klar"),
    RAIN("Regen"),
    THUNDER("Gewitter");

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