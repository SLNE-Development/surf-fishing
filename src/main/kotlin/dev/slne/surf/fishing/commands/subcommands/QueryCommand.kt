package dev.slne.surf.fishing.commands.subcommands

import dev.jorel.commandapi.CommandAPICommand
import dev.jorel.commandapi.arguments.LocationType
import dev.jorel.commandapi.kotlindsl.getValue
import dev.jorel.commandapi.kotlindsl.locationArgument
import dev.jorel.commandapi.kotlindsl.playerExecutor
import dev.jorel.commandapi.kotlindsl.subcommand
import dev.slne.surf.fishing.dialog.query.QueryDialog
import dev.slne.surf.fishing.dialog.query.QueryDialogData
import dev.slne.surf.fishing.utils.PermissionRegistry
import org.bukkit.Location

fun CommandAPICommand.queryCommand() = subcommand("query") {
    withPermission(PermissionRegistry.COMMAND_QUERY)

    locationArgument("location", LocationType.BLOCK_POSITION, optional = true)

    playerExecutor { player, args ->
        val location: Location? by args
        val finalLocation = location ?: player.location

        val data = QueryDialogData(location = finalLocation)
        player.showDialog(QueryDialog.create(data))
    }
}