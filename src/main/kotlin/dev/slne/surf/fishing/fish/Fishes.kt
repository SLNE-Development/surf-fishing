@file:Suppress("UnstableApiUsage")

package dev.slne.surf.fishing.fish

object Fishes {
    val entries: List<FishEntry> = buildList {
        addAll(OverworldFishes.entries)
        addAll(NetherFishes.entries)
        addAll(EndFishes.entries)
    }

    val defaultEntries: List<FishEntry> = entries.filter { it.defaultFish }
}