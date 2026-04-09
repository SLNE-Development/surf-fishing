@file:Suppress("UnstableApiUsage")

package dev.slne.surf.fishing.fish

import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.fishing.condition.conditions.EnvironmentCondition
import org.bukkit.World
import org.bukkit.inventory.ItemType

enum class NetherFishes(
    override val fish: FishableFish,
    override val defaultFish: Boolean = false,
) : FishEntry {
    LAVA_FISH(fishableFish {
        name = "Lavafisch"
        cleverName = "Ignis piscis"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }, true),

    ASH_FISH(fishableFish {
        name = "Aschefisch"
        cleverName = "Cinis piscis"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }, true),

    EMBER_FISH(fishableFish {
        name = "Glutfisch"
        cleverName = "Candor piscis"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    MAGMA_FISH(fishableFish {
        name = "Magmafisch"
        cleverName = "Magma piscis"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    NETHER_FISH(fishableFish {
        name = "Netherfisch"
        cleverName = "Infernus piscis"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    SOUL_FLAME(fishableFish {
        name = "Seelenflamme"
        cleverName = "Flamma animae"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    CRIMSON_FISH(fishableFish {
        name = "Karmesinfisch"
        cleverName = "Carminus piscis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    WARPED_FISH(fishableFish {
        name = "Wirrfisch"
        cleverName = "Distortus piscis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    NETHER_KING(fishableFish {
        name = "Netherkönig"
        cleverName = "Rex infernus"
        rarity = Rarity.LEGENDARY
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    });
}
