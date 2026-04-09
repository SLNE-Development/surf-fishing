package dev.slne.surf.fishing.condition.conditions

import dev.slne.surf.fishing.condition.FishableCondition
import dev.slne.surf.fishing.condition.FishableConditionClass
import dev.slne.surf.fishing.utils.Humidity
import org.bukkit.Location

class HumidityCondition : FishableCondition<Humidity>("Luftfeuchtigkeit") {
    override fun isMet(location: Location): Boolean {
        val humidity = Humidity.fromLocation(location)

        return predicate(humidity)
    }

    companion object : FishableConditionClass<Humidity, HumidityCondition>({
        HumidityCondition()
    })
}