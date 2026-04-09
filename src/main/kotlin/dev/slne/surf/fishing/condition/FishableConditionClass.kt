package dev.slne.surf.fishing.condition

import org.bukkit.block.Biome

open class FishableConditionClass<L : Comparable<L>, T : FishableCondition<L>>(
    val conditionFactory: () -> T,
) {
    private val valueMappers = mutableMapOf<Class<*>, (L) -> String>().apply {
        put(Biome::class.java) { (it as Biome).key().asString() }
    }

    fun fromObject(obj: L): T {
        return conditionFactory().apply {
            predicate = { it == obj }
            description = valueMappers[obj.javaClass]?.invoke(obj) ?: obj.toString()
        }
    }

    fun fromArray(array: Array<out L>): T {
        return conditionFactory().apply {
            predicate = { it in array }

            description = array.joinToString(", ") {
                valueMappers[it.javaClass]?.invoke(it) ?: it.toString()
            }
        }
    }

    fun fromRange(range: ClosedRange<L>): T {
        return conditionFactory().apply {
            predicate = { it in range }

            val start = range.start
            val end = range.endInclusive

            description = if (start == end) {
                valueMappers[start.javaClass]?.invoke(start) ?: start.toString()
            } else {
                val startStr = valueMappers[start.javaClass]?.invoke(start) ?: start.toString()
                val endStr = valueMappers[end.javaClass]?.invoke(end) ?: end.toString()

                "$startStr - $endStr"
            }
        }
    }

    operator fun invoke(obj: L): T = fromObject(obj)
    operator fun invoke(vararg values: L): T = fromArray(values)
    operator fun invoke(range: ClosedRange<L>): T = fromRange(range)
}