@file:Suppress("UnstableApiUsage")

package dev.slne.surf.fishing.fish

import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.fishing.condition.conditions.weather.WeatherTypeCondition
import dev.slne.surf.fishing.utils.WeatherType
import org.bukkit.Location
import org.bukkit.inventory.ItemType

enum class Fishes(
    val fish: FishableFish,
    val defaultFish: Boolean = false,
) {
    COD(fishableFish {
        name = "Kabeljau"
        cleverName = "Gadus morhua"
        rarity = Rarity.COMMON

        itemStack(ItemType.COD) {}
    }, true),
    SALMON(fishableFish {
        name = "Lachs"
        cleverName = "Gadus Salmo"
        rarity = Rarity.UNCOMMON

        itemStack(ItemType.SALMON) {}
    }, true),
    RAIN_FISH(fishableFish {
        name = "Regenfisch"
        cleverName = "Gadus Pluvia"
        rarity = Rarity.RARE

        itemStack(ItemType.ACACIA_BOAT) {}

        addCondition(WeatherTypeCondition.fromObject(WeatherType.RAIN))
    });

    companion object {
        fun randomFish(location: Location): FishableFish {
            val meetsConditions = entries.filter { fish ->
                fish.fish.meetsConditions(location)
            }

            return meetsConditions.random().fish
        }
    }
}