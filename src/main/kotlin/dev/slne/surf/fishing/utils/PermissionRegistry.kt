package dev.slne.surf.fishing.utils

import dev.slne.surf.api.paper.permission.PermissionRegistry

object PermissionRegistry : PermissionRegistry() {
    private const val PREFIX = "surf.fishing"
    private const val COMMAND_PREFIX = "$PREFIX.command"

    val COMMAND_BASE = create("$COMMAND_PREFIX.fishing")
    val COMMAND_INFO = create("$COMMAND_PREFIX.info")
    val COMMAND_QUERY = create("$COMMAND_PREFIX.query")
}