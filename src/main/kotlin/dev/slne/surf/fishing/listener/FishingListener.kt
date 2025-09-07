package dev.slne.surf.fishing.listener

import dev.slne.surf.fishing.fish.Fishes
import dev.slne.surf.surfapi.core.api.messages.adventure.playSound
import dev.slne.surf.surfapi.core.api.messages.adventure.sendText
import org.bukkit.Sound
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerFishEvent

object FishingListener : Listener {

    @EventHandler
    fun onPlayerFish(event: PlayerFishEvent) {
        if (event.state != PlayerFishEvent.State.CAUGHT_FISH) return

        event.caught?.remove()

        val player = event.player
        val hook = event.hook

        val randomFish = Fishes.randomFish(hook.location)
        val item = randomFish.item

        val toDrop = player.inventory.addItem(item)
        if (toDrop.isNotEmpty()) {
            toDrop.forEach { (_, itemStack) ->
                hook.world.dropItemNaturally(hook.location, itemStack)
            }
        } else {
            player.sendText {
                appendPrefix()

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

}