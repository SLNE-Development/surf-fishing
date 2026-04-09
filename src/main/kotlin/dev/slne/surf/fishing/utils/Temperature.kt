package dev.slne.surf.fishing.utils

import dev.slne.surf.api.core.messages.builder.SurfComponentBuilder
import org.bukkit.Location

typealias TemperatureArray = Array<Temperature>

enum class Temperature(
    displayName: SurfComponentBuilder.() -> Unit,
    val inTemperatureRange: (Double) -> Boolean
) {
    FREEZING({
        primary("Gefrierend")
    }, { it < 0.2 }),
    COLD({
        primary("Kalt")
    }, { it < 0.5 }),
    TEMPERATE({
        primary("Gemäßigt")
    }, { it < 1.0 }),
    WARM({
        primary("Warm")
    }, { it < 1.5 }),
    HOT({
        primary("Heiß")
    }, { true });

    val displayName = SurfComponentBuilder().apply(displayName).build()

    companion object {
        fun fromLocation(location: Location): Temperature {
            val world = location.world
            val biome = world.getBiome(location)
            val temperature = world.getTemperature(
                location.blockX, location.blockY, location.blockZ
            )

            // Special biome map if needed
            return when (biome) {
                else -> entries.sortedBy { it.ordinal }
                    .firstOrNull { it.inTemperatureRange(temperature) }
                    ?: TEMPERATE
            }
        }
    }
}