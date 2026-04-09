package dev.slne.surf.fishing.condition.conditions

import dev.slne.surf.fishing.condition.FishableCondition
import dev.slne.surf.fishing.condition.FishableConditionClass
import org.bukkit.Location
import org.bukkit.block.Biome

class BiomeCondition : FishableCondition<Biome>("Biom") {
    override fun isMet(location: Location): Boolean {
        val biome = location.world.getBiome(location)

        return predicate(biome)
    }

    companion object : FishableConditionClass<Biome, BiomeCondition>({
        BiomeCondition()
    })
}