package dev.slne.surf.fishing.utils

import dev.slne.surf.api.core.rarity.Rarity

fun mapRarity(rarity: Rarity): Double = when (rarity) {
    Rarity.COMMON -> 0.60
    Rarity.UNCOMMON -> 0.22
    Rarity.RARE -> 0.10
    Rarity.EPIC -> 0.05
    Rarity.LEGENDARY -> 0.02
    Rarity.MYTHIC -> 0.01
}