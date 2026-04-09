package dev.slne.surf.fishing.utils

import org.bukkit.Location

enum class Temperature(
    val displayName: String,
    val inTemperatureRange: (Double) -> Boolean
) {
    FREEZING("Gefrierend", { it < 0.2 }),
    COLD("Kalt", { it < 0.5 }),
    TEMPERATE("Gemäßigt", { it < 1.0 }),
    WARM("Warm", { it < 1.5 }),
    HOT("Heiß", { true });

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