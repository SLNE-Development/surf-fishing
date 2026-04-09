package dev.slne.surf.fishing.condition

import org.bukkit.Location

abstract class FishableCondition<T>(
    val name: String
) {
    internal var predicate: (T) -> Boolean = { true }

    /** Human-readable description of what this condition requires (e.g. "NORMAL", "WARM_OCEAN"). */
    var description: String = ""
        internal set

    /**
     * Checks if the fishable condition is met.
     *
     * @param location The location where the condition is being checked.
     *
     * @return True if the condition is met, false otherwise.
     */
    abstract fun isMet(location: Location): Boolean
}