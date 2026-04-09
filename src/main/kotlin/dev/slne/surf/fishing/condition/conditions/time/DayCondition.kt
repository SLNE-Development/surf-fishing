package dev.slne.surf.fishing.condition.conditions.time

import dev.slne.surf.fishing.condition.FishableCondition
import dev.slne.surf.fishing.condition.FishableConditionClass
import org.bukkit.Location

class DayCondition : FishableCondition<Boolean>("Tag") {
    override fun isMet(location: Location): Boolean {
        val isDay = location.world.isDayTime

        return predicate(isDay)
    }

    companion object : FishableConditionClass<Boolean, DayCondition>({
        DayCondition()
    })
}