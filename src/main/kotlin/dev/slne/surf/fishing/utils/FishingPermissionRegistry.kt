package dev.slne.surf.fishing.utils

import dev.slne.surf.api.paper.permission.PermissionRegistry

object FishingPermissionRegistry : PermissionRegistry() {
    private const val PREFIX = "surf.fishing"
    private const val COMMAND_PREFIX = "$PREFIX.command"

    val COMMAND_FISHING = create("$COMMAND_PREFIX.fishing")
    val COMMAND_QUERY = create("$COMMAND_PREFIX.query")
}