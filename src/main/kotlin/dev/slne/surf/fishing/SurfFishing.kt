package dev.slne.surf.fishing

import com.github.shynixn.mccoroutine.folia.SuspendingJavaPlugin
import dev.slne.surf.api.paper.event.register
import dev.slne.surf.fishing.commands.fishingCommand
import dev.slne.surf.fishing.listener.FishingListener
import org.bukkit.plugin.java.JavaPlugin

class SurfFishing : SuspendingJavaPlugin() {
    override suspend fun onEnableAsync() {
        FishingListener.register()

        fishingCommand()
    }
}

val plugin get() = JavaPlugin.getPlugin(SurfFishing::class.java)
