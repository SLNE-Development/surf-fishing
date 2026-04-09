package dev.slne.surf.fishing.condition.conditions

import dev.slne.surf.fishing.condition.FishableCondition
import dev.slne.surf.fishing.condition.FishableConditionClass
import org.bukkit.Location
import org.bukkit.Material

class WaterDepthCondition : FishableCondition<Int>("Wassertiefe") {
    override fun isMet(location: Location): Boolean {
        val inWater = location.block.type == Material.WATER
        var waterDepth = 0

        if (inWater) {
            var currentBlock = location.block

            while (currentBlock.type == Material.WATER && currentBlock.location.blockY >= currentBlock.world.minHeight) {
                waterDepth++
                currentBlock = currentBlock.getRelative(0, -1, 0)
            }
        }

        return predicate(waterDepth)
    }

    companion object : FishableConditionClass<Int, WaterDepthCondition>({
        WaterDepthCondition()
    })
}