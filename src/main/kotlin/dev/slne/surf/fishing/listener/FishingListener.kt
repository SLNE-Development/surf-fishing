package dev.slne.surf.fishing.listener

import dev.slne.surf.api.core.messages.adventure.playSound
import dev.slne.surf.api.core.messages.adventure.sendText
import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.api.core.util.random
import dev.slne.surf.fishing.fish.FishableFish
import dev.slne.surf.fishing.fish.Fishes
import dev.slne.surf.fishing.listener.FishingListener.rollRarity
import dev.slne.surf.fishing.utils.mapRarity
import dev.slne.surf.fishing.utils.selectRandom
import org.bukkit.Location
import org.bukkit.Sound
import org.bukkit.entity.Item
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerFishEvent

object FishingListener : Listener {
    /** Ordered list of rarities from most common to most rare, used for ceiling-based selection. */
    private val rarityOrder = listOf(
        Rarity.COMMON,
        Rarity.UNCOMMON,
        Rarity.RARE,
        Rarity.EPIC,
        Rarity.LEGENDARY,
        Rarity.MYTHIC,
    )

    @EventHandler
    fun onPlayerFish(event: PlayerFishEvent) {
        // Only proceed when the player actually caught something
        if (event.state != PlayerFishEvent.State.CAUGHT_FISH) return
        val caught = event.caught as? Item ?: return

        val player = event.player
        val hook = event.hook

        // Select a fish using the weighted rarity system based on the hook's location
        val randomFish = selectFish(hook.location)
        val item = randomFish.itemStack

        caught.itemStack = item

        player.sendText {
            appendInfoPrefix()

            info("Du hast ")
            append(randomFish.displayName)
            info(" gefangen!")
        }

        player.playSound(true) {
            type(Sound.ENTITY_PLAYER_LEVELUP)
            volume(.5f)
        }
    }

    /**
     * Selects a fish using a two-stage weighted rarity system:
     *
     * 1. Roll a "ceiling" rarity using [rollRarity] (e.g. EPIC).
     * 2. Build a pool of all condition-matching fish with rarity <= ceiling.
     * 3. Normalize the pool weights (via [mapRarity]) so they sum to 1.0 relative to each other.
     * 4. Perform a weighted random pick within that pool.
     *
     * This ensures that higher rarities are always possible when rolled,
     * but common fish still dominate within any given pool.
     */
    private fun selectFish(location: Location): FishableFish {
        // Filter all registered fish whose conditions are met at this location
        val conditionMatches = Fishes.entries.filter { it.fish.meetsConditions(location) }

        // If no conditions match at all, fall back to a random default fish
        if (conditionMatches.isEmpty()) {
            return Fishes.entries.filter { it.defaultFish }.selectRandom().fish
        }

        // Stage 1: Roll the maximum allowed rarity tier for this catch attempt
        val ceilingRarity = rollRarity()
        val ceilingOrdinal = rarityOrder.indexOf(ceilingRarity)

        // Stage 2: Build the pool — only fish with rarity at or below the ceiling
        val pool = conditionMatches.filter { entry ->
            rarityOrder.indexOf(entry.fish.rarity) <= ceilingOrdinal
        }

        // If the pool is empty (e.g. ceiling too low for any condition match), use defaults
        if (pool.isEmpty()) {
            val defaults = conditionMatches.filter { it.defaultFish }
            return if (defaults.isNotEmpty()) defaults.selectRandom().fish
            else conditionMatches.selectRandom().fish
        }

        // Stage 3: Invert mapRarity weights so rarer fish are favored within the pool.
        // e.g. COMMON(0.60) → 1/0.60 ≈ 1.67, EPIC(0.05) → 1/0.05 = 20.0
        val weightedPool = pool.map { entry ->
            entry to (1.0 / mapRarity(entry.fish.rarity).coerceAtLeast(0.001))
        }
        val totalWeight = weightedPool.sumOf { it.second }

        // Stage 4: Weighted random selection using cumulative distribution
        val roll = random.nextDouble() * totalWeight
        var cumulative = 0.0

        for ((entry, weight) in weightedPool) {
            cumulative += weight
            if (roll <= cumulative) {
                return entry.fish
            }
        }

        // Safety fallback in case of floating-point edge cases
        return pool.selectRandom().fish
    }

    /**
     * Rolls a ceiling [Rarity] using the weights defined in [mapRarity].
     *
     * A random value between 0.0 and 1.0 is compared against cumulative thresholds.
     * Example with default weights (0.60 / 0.22 / 0.10 / 0.05 / 0.02 / 0.01):
     *   - 0.00–0.60 → COMMON
     *   - 0.60–0.82 → UNCOMMON
     *   - 0.82–0.92 → RARE
     *   - 0.92–0.97 → EPIC
     *   - 0.97–0.99 → LEGENDARY
     *   - 0.99–1.00 → MYTHIC
     */
    private fun rollRarity(): Rarity {
        val roll = random.nextDouble()
        var threshold = 0.0

        for (rarity in rarityOrder) {
            threshold += mapRarity(rarity).coerceAtLeast(0.0)
            if (roll <= threshold) {
                return rarity
            }
        }

        // Fallback for floating-point rounding if thresholds don't quite reach 1.0
        return rarityOrder.last()
    }
}