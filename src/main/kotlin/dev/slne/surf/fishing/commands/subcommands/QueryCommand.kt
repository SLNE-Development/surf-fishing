package dev.slne.surf.fishing.commands.subcommands

import dev.jorel.commandapi.CommandAPICommand
import dev.jorel.commandapi.arguments.LocationType
import dev.jorel.commandapi.kotlindsl.getValue
import dev.jorel.commandapi.kotlindsl.locationArgument
import dev.jorel.commandapi.kotlindsl.playerExecutor
import dev.jorel.commandapi.kotlindsl.subcommand
import dev.slne.surf.api.core.messages.adventure.buildText
import dev.slne.surf.api.core.messages.adventure.sendText
import dev.slne.surf.fishing.utils.FishingPermissionRegistry
import dev.slne.surf.fishing.utils.Humidity
import dev.slne.surf.fishing.utils.Temperature
import dev.slne.surf.fishing.utils.WeatherType
import org.bukkit.Location

fun CommandAPICommand.queryCommand() = subcommand("query") {
    withPermission(FishingPermissionRegistry.COMMAND_QUERY)

    locationArgument("location", LocationType.BLOCK_POSITION, optional = true)

    playerExecutor { player, args ->
        val location: Location? by args

        val playerLocation = player.location
        val finalLocation = location ?: playerLocation

        val x = finalLocation.blockX
        val y = finalLocation.blockY
        val z = finalLocation.blockZ

        val world = finalLocation.world
        val biome = world.getBiome(finalLocation)

        val temperature = Temperature.fromLocation(finalLocation)
        val humidity = Humidity.fromLocation(finalLocation)
        val time = world.time
        val isDay = world.isDayTime
        val weatherType = WeatherType.fromLocation(finalLocation)
        val weatherDuration = when (weatherType) {
            WeatherType.CLEAR -> world.clearWeatherDuration
            WeatherType.RAIN -> world.weatherDuration
            WeatherType.THUNDER -> world.thunderDuration
        }

        val map = mapOf(
            "Biome" to biome.key.asString(),
            "Temperature" to temperature.name,
            "Humidity" to humidity.name,
            "Time" to time.toString(),
            "Is Day" to isDay.toString(),
            "Weather" to weatherType.name,
            "Weather Duration" to weatherDuration.toString(),
        )

        player.sendText {
            appendInfoPrefix()
            info("Querying information for ")
            variableValue("$x, $y, $z")
            info("...")

            appendMap(map, { key ->
                buildText {
                    variableKey(key)
                }
            }, { value ->
                buildText {
                    variableValue(value)
                }
            })
        }
    }
}