package dev.slne.surf.fishing.fishable

import dev.slne.surf.api.core.messages.adventure.text
import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.api.core.util.freeze
import dev.slne.surf.api.core.util.mutableObjectListOf
import dev.slne.surf.api.paper.builder.LoreBuilder
import dev.slne.surf.fishing.condition.FishableCondition
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.ComponentLike
import org.bukkit.Location

abstract class Fishable(
    name: String,
    description: LoreBuilder.() -> Unit = {},
    val rarity: Rarity,
    vararg conditions: FishableCondition<*>
) : ComponentLike {
    val displayName = text(name, rarity.color)
    val description = LoreBuilder().apply(description).build()

    private val _conditions = mutableObjectListOf<FishableCondition<*>>().apply {
        addAll(conditions)
    }
    val conditions get() = _conditions.freeze()

    override fun asComponent(): Component {
        return displayName
    }

    fun addCondition(condition: FishableCondition<*>) {
        _conditions.add(condition)
    }

    fun meetsConditions(location: Location): Boolean {
        return conditions.all { it.isMet(location) }
    }

    override fun toString(): String {
        return "Fishable(rarity=$rarity, displayName=$displayName, description=$description, conditions=$conditions)"
    }
}