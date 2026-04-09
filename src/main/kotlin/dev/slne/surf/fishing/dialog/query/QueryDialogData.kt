package dev.slne.surf.fishing.dialog.query

import dev.slne.surf.fishing.dialog.DialogData
import org.bukkit.Location

data class QueryDialogData(
    val location: Location,
    val searchQuery: String? = null,
) : DialogData

