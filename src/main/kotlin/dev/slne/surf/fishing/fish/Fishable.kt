package dev.slne.surf.fishing.fish

import dev.slne.surf.fishing.fish.utils.FishRarity
import dev.slne.surf.fishing.fish.utils.FishableCondition
import net.kyori.adventure.text.Component
import org.bukkit.Location
import org.bukkit.inventory.ItemStack


interface Fishable {

    val name: String
    val displayName: Component
    val lore: Component

    val rarity: FishRarity
    val item: ItemStack

    var timeCondition: FishableCondition
    var temperatureCondition: FishableCondition
    var humidityCondition: FishableCondition
    var weatherCondition: FishableCondition
    var waterDepthCondition: FishableCondition

    var locationCondition: FishableCondition
    var biomeCondition: FishableCondition

    fun meetsConditions(location: Location): Boolean {
        val conditionHelper = FishableCondition.ConditionHelper.fromLocation(location)

        val timeConditionMet = timeCondition.isMet(conditionHelper)
        val temperatureConditionMet = temperatureCondition.isMet(conditionHelper)
        val humidityConditionMet = humidityCondition.isMet(conditionHelper)
        val weatherConditionMet = weatherCondition.isMet(conditionHelper)
        val waterDepthConditionMet = waterDepthCondition.isMet(conditionHelper)
        val locationConditionMet = locationCondition.isMet(conditionHelper)
        val biomeConditionMet = biomeCondition.isMet(conditionHelper)

        return timeConditionMet && temperatureConditionMet && humidityConditionMet &&
                weatherConditionMet && waterDepthConditionMet && locationConditionMet && biomeConditionMet
    }

}