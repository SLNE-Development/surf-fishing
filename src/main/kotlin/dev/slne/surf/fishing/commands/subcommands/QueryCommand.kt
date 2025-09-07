package dev.slne.surf.fishing.commands.subcommands

import dev.jorel.commandapi.CommandAPICommand
import dev.jorel.commandapi.arguments.LocationType
import dev.jorel.commandapi.kotlindsl.getValue
import dev.jorel.commandapi.kotlindsl.locationArgument
import dev.jorel.commandapi.kotlindsl.playerExecutor
import dev.jorel.commandapi.kotlindsl.subcommand
import dev.slne.surf.fishing.fish.utils.FishableCondition
import dev.slne.surf.fishing.utils.FishingPermissionRegistry
import dev.slne.surf.surfapi.core.api.messages.adventure.buildText
import dev.slne.surf.surfapi.core.api.messages.adventure.sendText
import org.bukkit.Location

fun CommandAPICommand.queryCommand() = subcommand("query") {
    withPermission(FishingPermissionRegistry.COMMAND_QUERY)

    locationArgument("location", LocationType.BLOCK_POSITION, optional = true)

    playerExecutor { player, args ->
        val location: Location? by args

        val playerLocation = player.location
        val finalLocation = location ?: playerLocation

        val helper = FishableCondition.ConditionHelper.fromLocation(finalLocation)
        val x = finalLocation.blockX
        val y = finalLocation.blockY
        val z = finalLocation.blockZ

        val map = mapOf(
            "Biome" to helper.biome.toString(),
            "Temperature" to String.format("%.2f", helper.temperature),
            "Humidity" to String.format("%.2f", helper.humidity),
            "Time" to helper.time.first.toString(),
            "Is Day" to helper.time.second.toString(),
            "Weather" to helper.weather.first.name,
            "Weather Duration" to helper.weather.second.toString(),
        )

        player.sendText {
            appendPrefix()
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