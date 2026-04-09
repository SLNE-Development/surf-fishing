package dev.slne.surf.fishing.utils

import org.bukkit.Location

enum class Humidity(
    val displayName: String,
    val inHumidityRange: (Double) -> Boolean
) {
    ARID("Dürr", { it < 0.2 }),
    DRY("Trocken", { it < 0.4 }),
    MILD("Mild", { it < 0.7 }),
    HUMID("Feucht", { it < 0.9 }),
    WET("Nass", { true });

    companion object {
        fun fromLocation(location: Location): Humidity {
            val world = location.world
            val biome = world.getBiome(location)
            val humidity = world.getHumidity(
                location.blockX, location.blockY, location.blockZ
            )

            val weatherType = WeatherType.fromLocation(location)
            if (weatherType == WeatherType.RAIN) {
                return WET
            }

            // Special biome map if needed
            return when (biome) {
                else -> entries.sortedBy { it.ordinal }
                    .firstOrNull { it.inHumidityRange(humidity) }
                    ?: MILD
            }
        }
    }
}