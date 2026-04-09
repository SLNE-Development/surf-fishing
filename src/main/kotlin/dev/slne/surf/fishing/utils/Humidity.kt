package dev.slne.surf.fishing.utils

import dev.slne.surf.api.core.messages.builder.SurfComponentBuilder
import org.bukkit.Location

typealias HumidityArray = Array<Humidity>

enum class Humidity(
    displayName: SurfComponentBuilder.() -> Unit,
    val inHumidityRange: (Double) -> Boolean
) {
    ARID({
        primary("Dürr")
    }, { it < 0.2 }),
    DRY({
        primary("Trocken")
    }, { it < 0.4 }),
    MILD({
        primary("Mild")
    }, { it < 0.7 }),
    HUMID({
        primary("Feucht")
    }, { it < 0.9 }),
    WET({
        primary("Nass")
    }, { true });

    val displayName = SurfComponentBuilder.builder().apply(displayName).build()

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