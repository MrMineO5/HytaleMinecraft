package app.ultradev.hytaleminecraft

import com.hypixel.hytale.component.ArchetypeChunk
import com.hypixel.hytale.component.CommandBuffer
import com.hypixel.hytale.component.Store
import com.hypixel.hytale.component.query.Query
import com.hypixel.hytale.component.system.tick.EntityTickingSystem
import com.hypixel.hytale.server.core.entity.entities.Player
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore

object PlayerTickingSystem : EntityTickingSystem<EntityStore>() {
    override fun getQuery(): Query<EntityStore> {
        return Player.getComponentType()
    }

    override fun tick(
        dt: Float,
        index: Int,
        archetypeChunk: ArchetypeChunk<EntityStore>,
        store: Store<EntityStore>,
        commandBuffer: CommandBuffer<EntityStore>
    ) {
        val player = archetypeChunk.getComponent(index, Player.getComponentType()) ?: return

        player.hudManager.setCustomHud(
            player.playerRef,
            HotbarHUD(player)
        )
    }
}