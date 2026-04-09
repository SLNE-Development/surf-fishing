@file:Suppress("UnstableApiUsage")

package dev.slne.surf.fishing.dialog

import dev.slne.surf.api.core.font.toSmallCaps
import dev.slne.surf.api.core.messages.adventure.appendNewline
import dev.slne.surf.api.core.messages.adventure.plain
import dev.slne.surf.api.core.messages.adventure.text
import dev.slne.surf.api.paper.dialog.base
import dev.slne.surf.api.paper.dialog.dialog
import dev.slne.surf.api.paper.dialog.type
import dev.slne.surf.fishing.fish.FishableFish
import io.papermc.paper.dialog.Dialog
import org.bukkit.entity.Player

object FishInfoDialog {
    fun <T : DialogData> create(
        fish: FishableFish,
        data: T,
        backAction: (Player, T) -> Unit
    ): Dialog = dialog {
        base {
            title {
                primary("Fische - ")
                append(fish)
            }

            externalTitle(text(fish.displayName.plain()))

            body {
                plainMessage {
                    primary("Informationen: ".toSmallCaps())
                    appendNewline(2)

                    val cleverName = fish.cleverName
                        .replace("Ä", "Ae")
                        .replace("Ö", "Oe")
                        .replace("Ü", "Ue")
                        .replace("ä", "ae")
                        .replace("ö", "oe")
                        .replace("ü", "ue")

                    variableKey("Name: ".toSmallCaps())
                    append(fish.displayName)
                    spacer(" ($cleverName)")
                    appendNewline()

                    variableKey("Seltenheit: ".toSmallCaps())
                    append(fish.rarity.displayName)

                    if (fish.conditions.isNotEmpty()) {
                        appendNewline(2)
                        variableKey("Bedingungen: ".toSmallCaps())
                        appendNewline()

                        for (condition in fish.conditions) {
                            appendNewline()
                            spacer(" • ")
                            variableKey(condition.name)
                            spacer(": ")
                            variableValue(condition.description.ifEmpty { "—" })
                        }
                    }

                    if (fish.description.isNotEmpty()) {
                        appendNewline(2)
                        variableKey("Beschreibung: ".toSmallCaps())
                        appendNewline(2)
                        append(fish.description)
                    }
                }
            }
        }

        type {
            notice {
                label(text("Zurück"))

                action {
                    playerCallback {
                        backAction(it, data)
                    }
                }
            }
        }
    }
}