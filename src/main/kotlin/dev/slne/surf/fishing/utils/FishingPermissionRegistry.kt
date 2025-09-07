package dev.slne.surf.fishing.utils

import dev.slne.surf.surfapi.bukkit.api.permission.PermissionRegistry

object FishingPermissionRegistry : PermissionRegistry() {

    private val PREFIX = "surf.fishing"
    private val COMMAND_PREFIX = "$PREFIX.command"

    val COMMAND_FISHING = "$COMMAND_PREFIX.fishing"
    val COMMAND_QUERY = "$COMMAND_PREFIX.query"

}