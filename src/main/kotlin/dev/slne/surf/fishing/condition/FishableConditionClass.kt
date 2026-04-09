package dev.slne.surf.fishing.condition

import dev.slne.surf.fishing.utils.Humidity
import dev.slne.surf.fishing.utils.Temperature
import dev.slne.surf.fishing.utils.WeatherType
import org.bukkit.World
import org.bukkit.block.Biome


open class FishableConditionClass<L : Comparable<L>, T : FishableCondition<L>>(
    val conditionFactory: () -> T,
) {
    private val valueMappers = mutableMapOf<Class<*>, (L) -> String>().apply {
        put(Biome::class.java) { (it as Biome).key().asString() }
        put(Humidity::class.java) { (it as Humidity).displayName }
        put(Temperature::class.java) { (it as Temperature).displayName }
        put(WeatherType::class.java) { (it as WeatherType).displayName }
        put(World.Environment::class.java) {
            when (it as World.Environment) {
                World.Environment.NORMAL -> "Overworld"
                World.Environment.NETHER -> "Nether"
                World.Environment.THE_END -> "End"
                World.Environment.CUSTOM -> "Benutzerdefiniert"
            }
        }
    }

    private fun invokeValueMapper(obj: L): String {
        if (obj is Boolean) {
            return if (obj) "Ja" else "Nein"
        }

        val javaClass = obj.javaClass

        valueMappers.forEach { (clazz, function) ->
            if (clazz.isAssignableFrom(javaClass)) {
                return function.invoke(obj)
            }
        }

        return obj.toString()
    }

    fun fromObject(obj: L): T {
        return conditionFactory().apply {
            predicate = { it == obj }
            description = invokeValueMapper(obj)
        }
    }

    fun fromArray(array: Array<out L>): T {
        return conditionFactory().apply {
            predicate = { it in array }

            description = array.joinToString(", ") {
                invokeValueMapper(it)
            }
        }
    }

    fun fromRange(range: ClosedRange<L>): T {
        return conditionFactory().apply {
            predicate = { it in range }

            val start = range.start
            val end = range.endInclusive

            description = if (start == end) {
                invokeValueMapper(start)
            } else {
                val startStr = invokeValueMapper(start)
                val endStr = invokeValueMapper(end)

                "$startStr - $endStr"
            }
        }
    }

    operator fun invoke(obj: L): T = fromObject(obj)
    operator fun invoke(vararg values: L): T = fromArray(values)
    operator fun invoke(range: ClosedRange<L>): T = fromRange(range)
}