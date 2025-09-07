package dev.slne.surf.fishing

import com.github.shynixn.mccoroutine.folia.SuspendingJavaPlugin
import dev.slne.surf.fishing.commands.fishingCommand
import dev.slne.surf.fishing.listener.ListenerManager
import org.bukkit.plugin.java.JavaPlugin

val plugin: SurfFishing get() = JavaPlugin.getPlugin(SurfFishing::class.java)

class SurfFishing : SuspendingJavaPlugin() {

    override suspend fun onEnableAsync() {
        ListenerManager.register()

        fishingCommand()
    }

}