package dev.slne.surf.fishing.utils

import dev.slne.surf.api.core.messages.builder.SurfComponentBuilder
import org.bukkit.Location

enum class WeatherType(
    displayName: SurfComponentBuilder.() -> Unit
) {
    CLEAR({
        primary("Klar")
    }),
    RAIN({
        primary("Regen")
    }),
    THUNDER({
        primary("Gewitter")
    });

    val displayName = SurfComponentBuilder.builder().apply(displayName).build()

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