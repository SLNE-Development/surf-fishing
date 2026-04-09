package dev.slne.surf.fishing.listener

import dev.slne.surf.api.core.messages.adventure.playSound
import dev.slne.surf.api.core.messages.adventure.sendText
import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.api.core.util.random
import dev.slne.surf.fishing.fish.FishableFish
import dev.slne.surf.fishing.fish.Fishes
import dev.slne.surf.fishing.utils.mapRarity
import dev.slne.surf.fishing.utils.selectRandom
import dev.slne.surf.fishing.utils.selectRandomOrNull
import org.bukkit.Location
import org.bukkit.Sound
import org.bukkit.entity.Item
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerFishEvent

object FishingListener : Listener {
    private val rarityOrder = listOf(
        Rarity.COMMON,
        Rarity.UNCOMMON,
        Rarity.RARE,
        Rarity.EPIC,
        Rarity.LEGENDARY,
        Rarity.MYTHIC
    )

    @EventHandler
    fun onPlayerFish(event: PlayerFishEvent) {
        if (event.state != PlayerFishEvent.State.CAUGHT_FISH) return
        val caught = event.caught as? Item ?: return

        val player = event.player
        val hook = event.hook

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

    private fun selectFish(location: Location): FishableFish {
        val roll = random.nextDouble()
        val selectedRarity = selectRarity(roll)

        val conditionMatches = Fishes.entries.filter { it.fish.meetsConditions(location) }
        val rarityMatches = conditionMatches.filter { it.fish.rarity == selectedRarity }

        if (rarityMatches.isNotEmpty()) {
            return rarityMatches.selectRandom().fish
        }

        val defaultConditionMatches = conditionMatches.filter { it.defaultFish }
        if (defaultConditionMatches.isNotEmpty()) {
            return defaultConditionMatches.selectRandom().fish
        }

        return conditionMatches.selectRandomOrNull()?.fish ?: Fishes.entries.selectRandom().fish
    }

    private fun selectRarity(roll: Double): Rarity {
        var threshold = 0.0

        for (rarity in rarityOrder) {
            threshold += mapRarity(rarity)

            if (roll <= threshold) {
                return rarity
            }
        }

        // Fallback falls Rundungsfehler die Summe knapp unter 1.0 halten.
        return rarityOrder.last()
    }
}