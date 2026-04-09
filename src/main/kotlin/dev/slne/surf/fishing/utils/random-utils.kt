package dev.slne.surf.fishing.utils

import dev.slne.surf.api.core.util.random

fun <T> List<T>.selectRandom(): T =
    selectRandomOrNull() ?: throw NoSuchElementException("Cannot select element from empty list.")

fun <T> List<T>.selectRandomOrNull(): T? {
    if (isEmpty()) return null

    return get(random.nextInt(size))
}