package dev.slne.surf.fishing.commands

import dev.jorel.commandapi.kotlindsl.commandAPICommand
import dev.slne.surf.fishing.commands.subcommands.infoCommand
import dev.slne.surf.fishing.commands.subcommands.queryCommand
import dev.slne.surf.fishing.utils.PermissionRegistry

fun fishingCommand() = commandAPICommand("fishing") {
    withPermission(PermissionRegistry.COMMAND_BASE)

    infoCommand()
    queryCommand()
}