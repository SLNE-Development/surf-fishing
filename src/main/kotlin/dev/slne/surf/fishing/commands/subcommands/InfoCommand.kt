package dev.slne.surf.fishing.commands.subcommands

import dev.jorel.commandapi.CommandAPICommand
import dev.jorel.commandapi.kotlindsl.getValue
import dev.jorel.commandapi.kotlindsl.greedyStringArgument
import dev.jorel.commandapi.kotlindsl.playerExecutor
import dev.jorel.commandapi.kotlindsl.subcommand
import dev.slne.surf.fishing.dialog.info.FishDialog
import dev.slne.surf.fishing.dialog.info.FishDialogData
import dev.slne.surf.fishing.utils.PermissionRegistry

fun CommandAPICommand.infoCommand() = subcommand("info") {
    withPermission(PermissionRegistry.COMMAND_INFO)

    greedyStringArgument("searchQuery", optional = true)

    playerExecutor { player, arguments ->
        val searchQuery: String? by arguments

        val data = FishDialogData(searchQuery = searchQuery)
        player.showDialog(FishDialog.create(data))
    }
}