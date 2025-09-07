package dev.slne.surf.fishing.fish

import dev.slne.surf.fishing.fish.utils.FishRarity
import dev.slne.surf.fishing.fish.utils.FishableCondition
import dev.slne.surf.fishing.utils.weather.WeatherType
import dev.slne.surf.surfapi.core.api.messages.adventure.buildText
import dev.slne.surf.surfapi.core.api.util.mutableObjectSetOf
import org.bukkit.Location

enum class Fishes(val fish: FishableFish) {

    DEFAULT_FISH(fishableFish("Fisch", buildText {
        primary("Fisch")
    }) { }),

    MOONLIGHT_FISH(fishableFish("Mondbeter", buildText {
        primary("Mondbeter")
    }, buildText {

    }, FishRarity.EPIC) {
        timeCondition = FishableCondition.TIME_RANGE(12000L..1000L, false)
    }),

    RAINY_FISH(fishableFish("Regenfisch", buildText {
        primary("Regenfisch")
    }, buildText {

    }, FishRarity.RARE) {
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