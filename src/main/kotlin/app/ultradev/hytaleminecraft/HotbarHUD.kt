package app.ultradev.hytaleminecraft

import com.hypixel.hytale.server.core.entity.entities.Player
import com.hypixel.hytale.server.core.entity.entities.player.hud.CustomUIHud
import com.hypixel.hytale.server.core.modules.entitystats.EntityStatMap
import com.hypixel.hytale.server.core.modules.entitystats.EntityStatsModule
import com.hypixel.hytale.server.core.modules.entitystats.asset.EntityStatType
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder

class HotbarHUD(player: Player) : CustomUIHud(player.playerRef) {
    val selectedSlot = player.inventory.activeHotbarSlot.toInt()
    val hotbar = player.inventory.hotbar.clone()
    val healthFraction: Float
    val foodFraction: Float

    init {
        val entityStatMapComponent: EntityStatMap? =
            player.reference?.let {
                it.store.getComponent(it, EntityStatsModule.get().entityStatMapComponentType)
            }
        val entityStatIndex = EntityStatType.getAssetMap().getIndex("Health")
        healthFraction = (entityStatMapComponent?.get(entityStatIndex)?.get() ?: 0f) / 100

        val foodStatIndex = EntityStatType.getAssetMap().getIndex("Stamina")
        foodFraction = (entityStatMapComponent?.get(foodStatIndex)?.get() ?: 0f) / 10
    }

    override fun build(builder: UICommandBuilder) {
        builder.append("HUD/Minecraft/Hotbar/Hotbar.ui")

        for (i in 0..<hotbar.capacity) {
            builder
                .append("#Hotbar",
                    if (i == selectedSlot) "HUD/Minecraft/Hotbar/Hotbar_Slot_Selected.ui" else "HUD/Minecraft/Hotbar/Hotbar_Slot.ui")

            val item = hotbar.getItemStack(i.toShort()) ?: continue
            builder.set("#Hotbar[$i] #Slot.ItemId", item.itemId)
        }

        val halfHeartCount = (healthFraction * 20).toInt()
        for (i in 0..<10) {
            builder.append("#HealthBar", "HUD/Minecraft/Hotbar/Heart_Container.ui")
            if (i*2 + 2 <= halfHeartCount) {
                builder.set("#HealthBar[$i] #Heart.Background", "HUD/Minecraft/Hotbar/Image/heart_full.png")
            } else if (i*2 + 1 <= halfHeartCount) {
                builder.set("#HealthBar[$i] #Heart.Background", "HUD/Minecraft/Hotbar/Image/heart_half.png")
            }
        }

        val halfFoodCount = (foodFraction * 20).toInt()
        for (i in 0..<10) {
            builder.append("#FoodBar", "HUD/Minecraft/Hotbar/Food_Container.ui")
            if ((9-i)*2 + 2 <= halfFoodCount) {
                builder.set("#FoodBar[$i] #Bar.Background", "HUD/Minecraft/Hotbar/Image/food_full.png")
            } else if ((9-i)*2 + 1 <= halfFoodCount) {
                builder.set("#FoodBar[$i] #Bar.Background", "HUD/Minecraft/Hotbar/Image/food_half.png")
            }
        }
    }
}