package dev.slne.surf.fishing.fish

import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.api.paper.builder.LoreBuilder
import dev.slne.surf.api.paper.builder.buildLore
import dev.slne.surf.api.paper.builder.displayName
import dev.slne.surf.fishing.condition.FishableCondition
import dev.slne.surf.fishing.fishable.Fishable
import org.bukkit.inventory.ItemStack

class FishableFish(
    name: String,
    val cleverName: String,
    description: LoreBuilder.() -> Unit = {},
    rarity: Rarity,
    itemStack: ItemStack,
    vararg conditions: FishableCondition<*>,
) : Fishable(
    name = name,
    description = description,
    rarity = rarity,
    conditions = conditions
) {
    val itemStack = itemStack.apply {
        displayName(displayName)

        val description = LoreBuilder().apply(description).build()

        buildLore {
            emptyLine()
            if (description.isNotEmpty()) {
                line {
                    append(description)
                }
                emptyLine()
            }
            line {
                spacer("-".repeat(10))
            }
            emptyLine()
            line {
                spacer(cleverName)
            }
            emptyLine()
            line {
                variableKey("Seltenheit: ")
                append(rarity.displayName)
            }
        }
    }

    override fun toString(): String {
        return "FishableFish(cleverName='$cleverName', itemStack=$itemStack) ${super.toString()}"
    }
}