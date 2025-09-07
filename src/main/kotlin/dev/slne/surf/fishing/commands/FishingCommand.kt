package dev.slne.surf.fishing.commands

import dev.jorel.commandapi.kotlindsl.commandAPICommand
import dev.slne.surf.fishing.commands.subcommands.queryCommand
import dev.slne.surf.fishing.utils.FishingPermissionRegistry

fun fishingCommand() = commandAPICommand("fishing") {
    withPermission(FishingPermissionRegistry.COMMAND_FISHING)

    queryCommand()
}