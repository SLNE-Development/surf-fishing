package dev.slne.surf.fishing.fish

import dev.slne.surf.fishing.fish.utils.FishRarity
import dev.slne.surf.fishing.fish.utils.FishableCondition
import dev.slne.surf.surfapi.bukkit.api.builder.buildLore
import dev.slne.surf.surfapi.bukkit.api.builder.displayName
import dev.slne.surf.surfapi.core.api.messages.adventure.buildText
import net.kyori.adventure.text.Component
import org.bukkit.Material
import org.bukkit.inventory.ItemStack
import dev.slne.surf.surfapi.bukkit.api.builder.ItemStack as SurfItemStack

fun fishableFish(
    name: String,
    displayName: Component = buildText {
        primary(name)
    },
    lore: Component = Component.empty(),
    rarity: FishRarity = FishRarity.COMMON,
    item: ItemStack = ItemStack(Material.COD),
    init: FishableFish.() -> Unit
): FishableFish {
    return object : FishableFish(name, displayName, lore, rarity, item) {
        init {
            this.init()
        }
    }
}

abstract class FishableFish(
    override val name: String,
    override val displayName: Component,
    override val lore: Component,
    override val rarity: FishRarity,
    private val rawItemStack: ItemStack,
) : Fishable {

    override val item: ItemStack
        get() = SurfItemStack(rawItemStack.type, rawItemStack.amount) {
            displayName(displayName)

            buildLore {
                line {
                    append(this@FishableFish.lore)
                }

                line { }
                line {
                    spacer("-".repeat(10))
                }
                line { }

                line {
                    variableKey("Rarity: ")
                    append(this@FishableFish.rarity.displayName)
                }
            }
        }

    override var timeCondition: FishableCondition = FishableCondition.ALWAYS
    override var temperatureCondition: FishableCondition = FishableCondition.ALWAYS
    override var humidityCondition: FishableCondition = FishableCondition.ALWAYS
    override var weatherCondition: FishableCondition = FishableCondition.ALWAYS
    override var waterDepthCondition: FishableCondition = FishableCondition.ALWAYS

    override var locationCondition: FishableCondition = FishableCondition.ALWAYS
    override var biomeCondition: FishableCondition = FishableCondition.ALWAYS

}