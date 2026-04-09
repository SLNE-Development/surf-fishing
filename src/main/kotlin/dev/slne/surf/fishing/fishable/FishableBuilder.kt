package dev.slne.surf.fishing.fishable

import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.api.core.util.mutableObjectListOf
import dev.slne.surf.api.paper.builder.LoreBuilder
import dev.slne.surf.fishing.condition.FishableCondition

abstract class FishableBuilder<T : Fishable> {
    open var name: String? = null
    open var rarity: Rarity = Rarity.COMMON
    protected var description: (LoreBuilder.() -> Unit)? = null
    private val conditions = mutableObjectListOf<FishableCondition<*>>()

    fun description(builder: LoreBuilder.() -> Unit) {
        this.description = builder
    }

    fun addCondition(condition: FishableCondition<*>) {
        conditions.add(condition)
    }

    fun build(): T {
        require(name != null) { "Name must be set in fishable fish builder" }

        return build0().apply {
            this@FishableBuilder.conditions.forEach { this@apply.addCondition(it) }
        }
    }

    protected abstract fun build0(): T
}