package dev.slne.surf.fishing.listener

import dev.slne.surf.api.core.messages.adventure.playSound
import dev.slne.surf.api.core.messages.adventure.sendText
import dev.slne.surf.fishing.fish.Fishes
import org.bukkit.Sound
import org.bukkit.entity.Item
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerFishEvent

object FishingListener : Listener {
    @EventHandler
    fun onPlayerFish(event: PlayerFishEvent) {
        if (event.state != PlayerFishEvent.State.CAUGHT_FISH) return
        val caught = event.caught as? Item ?: return

        val player = event.player
        val hook = event.hook

        val randomFish = Fishes.randomFish(hook.location)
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
}