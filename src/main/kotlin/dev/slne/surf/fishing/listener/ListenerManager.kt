package dev.slne.surf.fishing.listener

import dev.slne.surf.surfapi.bukkit.api.event.register

object ListenerManager {

    fun register() {
        FishingListener.register()
    }

}