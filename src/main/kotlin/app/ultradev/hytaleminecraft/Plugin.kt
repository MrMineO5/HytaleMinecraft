package app.ultradev.hytaleminecraft

import com.hypixel.hytale.protocol.packets.interface_.HudComponent
import com.hypixel.hytale.server.core.entity.entities.Player
import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent
import com.hypixel.hytale.server.core.plugin.JavaPlugin
import com.hypixel.hytale.server.core.plugin.JavaPluginInit

class Plugin(init: JavaPluginInit) : JavaPlugin(init) {
    override fun setup() {
        eventRegistry.register(PlayerConnectEvent::class.java) { event ->
            val player = event.holder.getComponent(Player.getComponentType()) ?: return@register

            player.hudManager.hideHudComponents(event.playerRef,
                HudComponent.Hotbar,
                HudComponent.Health,
                HudComponent.Stamina
            )
        }

        entityStoreRegistry.registerSystem(PlayerTickingSystem)
    }
}