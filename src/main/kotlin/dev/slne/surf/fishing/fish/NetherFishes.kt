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
    LAVAFISCH(fishableFish {
        name = "Lavafisch"
        cleverName = "Ignis piscis"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }, true),

    ASCHEFISCH(fishableFish {
        name = "Aschefisch"
        cleverName = "Cinis piscis"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }, true),

    GLUTFISCH(fishableFish {
        name = "Glutfisch"
        cleverName = "Candor piscis"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    MAGMAFISCH(fishableFish {
        name = "Magmafisch"
        cleverName = "Magma piscis"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    NETHERFISCH(fishableFish {
        name = "Netherfisch"
        cleverName = "Infernus piscis"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    SEELENFLAMME(fishableFish {
        name = "Seelenflamme"
        cleverName = "Flamma animae"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    KARMESINFISCH(fishableFish {
        name = "Karmesinfisch"
        cleverName = "Carminus piscis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    WIRRFISCH(fishableFish {
        name = "Wirrfisch"
        cleverName = "Distortus piscis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    }),

    NETHERKOENIG(fishableFish {
        name = "Netherkönig"
        cleverName = "Rex infernus"
        rarity = Rarity.LEGENDARY
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NETHER))
    });
}

