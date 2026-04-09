package dev.slne.surf.fishing.condition.conditions

import dev.slne.surf.fishing.condition.FishableCondition
import dev.slne.surf.fishing.condition.FishableConditionClass
import org.bukkit.Location
import org.bukkit.World

class EnvironmentCondition : FishableCondition<World.Environment>("Umgebung") {
    override fun isMet(location: Location): Boolean {
        val environment = location.world.environment

        return predicate(environment)
    }

    companion object : FishableConditionClass<World.Environment, EnvironmentCondition>({
        EnvironmentCondition()
    })
}