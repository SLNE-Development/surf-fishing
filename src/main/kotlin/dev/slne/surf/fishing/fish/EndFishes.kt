@file:Suppress("UnstableApiUsage")

package dev.slne.surf.fishing.fish

import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.fishing.condition.conditions.EnvironmentCondition
import org.bukkit.World
import org.bukkit.inventory.ItemType

enum class EndFishes(
    override val fish: FishableFish,
    override val defaultFish: Boolean = false,
) : FishEntry {
    ENDER_FISH(fishableFish {
        name = "Enderfisch"
        cleverName = "Ender piscis"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.THE_END))
    }, true),

    CHORUS_SWALLOWER(fishableFish {
        name = "Chorschlucker"
        cleverName = "Chorus piscis"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.THE_END))
    }),

    VOID_FISH(fishableFish {
        name = "Voidfisch"
        cleverName = "Vacuum piscis"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.THE_END))
    }),

    SHULKER_FISH(fishableFish {
        name = "Shulkerfisch"
        cleverName = "Shulker piscis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.THE_END))
    }),

    ENDER_DRAGON_FISH(fishableFish {
        name = "Enderdrachenfisch"
        cleverName = "Draco ender"
        rarity = Rarity.LEGENDARY
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.THE_END))
    }),

    END_KING(fishableFish {
        name = "Endkönig"
        cleverName = "Rex finis"
        rarity = Rarity.MYTHIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.THE_END))
    });
}
