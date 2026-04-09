package dev.slne.surf.fishing.fish

import dev.slne.surf.api.paper.builder.buildItem
import dev.slne.surf.fishing.fishable.FishableBuilder
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.ItemType

fun fishableFish(block: FishableFishBuilder.() -> Unit) = FishableFishBuilder().apply(block).build()

class FishableFishBuilder : FishableBuilder<FishableFish>() {
    var cleverName: String? = null
    private var itemStack: ItemStack? = null

    fun itemStack(
        itemType: ItemType,
        amount: Int = 1,
        init: ItemStack.() -> Unit,
    ) {
        itemStack = buildItem(itemType, amount) {
            apply(init)
        }
    }

    override fun build0(): FishableFish {
        require(itemStack != null) { "ItemStack must be set in fishable fish builder" }
        require(cleverName != null) { "CleverName must be set in fishable fish builder" }

        return FishableFish(
            name = name!!,
            cleverName = cleverName!!,
            description = description ?: {},
            rarity = rarity,
            itemStack = itemStack!!
        )
    }
}