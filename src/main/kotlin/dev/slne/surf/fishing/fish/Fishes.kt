package dev.slne.surf.fishing.fish

import dev.slne.surf.api.core.messages.adventure.buildText
import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.api.core.util.mutableObjectSetOf
import dev.slne.surf.fishing.utils.weather.WeatherType
import org.bukkit.Location

enum class Fishes(val fish: FishableFish) {
    DEFAULT_FISH(fishableFish("Fisch", {
        primary("Fisch")
    }) { }),

    MOONLIGHT_FISH(fishableFish("Mondbeter", {
        primary("Mondbeter")
    }, buildText {

    }, Rarity.EPIC) {
        timeCondition = FishableCondition.TIME_RANGE(12000L downTo 1000L, false)
    }),

    RAINY_FISH(fishableFish("Regenfisch", {
        primary("Regenfisch")
    }, buildText {

    }, Rarity.RARE) {
        weatherCondition = FishableCondition.WEATHER(WeatherType.RAIN, null)
    });

    companion object {
        fun randomFish(location: Location): FishableFish {
            val meetsConditions = mutableObjectSetOf<Fishes>()

            entries.filterNot { it == DEFAULT_FISH }.forEach { fish ->
                if (fish.fish.meetsConditions(location)) {
                    meetsConditions.add(fish)
                }
            }

            return if (meetsConditions.isNotEmpty()) {
                meetsConditions.random().fish
            } else {
                DEFAULT_FISH.fish
            }
        }
    }

}