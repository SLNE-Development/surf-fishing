package dev.slne.surf.fishing.condition

open class FishableConditionClass<L : Comparable<L>, T : FishableCondition<L>>(
    val conditionFactory: () -> T,
) {
    fun fromObject(obj: L): T {
        return conditionFactory().apply {
            predicate = { it == obj }
        }
    }

    fun fromArray(array: Array<out L>): T {
        return conditionFactory().apply {
            predicate = { it in array }
        }
    }

    fun fromRange(range: ClosedRange<L>): T {
        return conditionFactory().apply {
            predicate = { it in range }
        }
    }

    operator fun invoke(obj: L): T = fromObject(obj)
    operator fun invoke(vararg values: L): T = fromArray(values)
    operator fun invoke(range: ClosedRange<L>): T = fromRange(range)
}