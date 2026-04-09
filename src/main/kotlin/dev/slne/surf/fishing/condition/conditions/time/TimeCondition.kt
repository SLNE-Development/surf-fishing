package dev.slne.surf.fishing.condition.conditions.time

import dev.slne.surf.fishing.condition.FishableCondition
import dev.slne.surf.fishing.condition.FishableConditionClass
import org.bukkit.Location

class TimeCondition : FishableCondition<Long>("Zeit") {
    override fun isMet(location: Location): Boolean {
        val time = location.world.time

        return predicate(time)
    }

    companion object : FishableConditionClass<Long, TimeCondition>({
        TimeCondition()
    })
}