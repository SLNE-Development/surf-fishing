@file:Suppress("UnstableApiUsage")

package dev.slne.surf.fishing.dialog.info

import dev.slne.surf.api.core.messages.adventure.plain
import dev.slne.surf.api.paper.dialog.base
import dev.slne.surf.api.paper.dialog.builder.actionButton
import dev.slne.surf.api.paper.dialog.dialog
import dev.slne.surf.api.paper.dialog.type
import dev.slne.surf.fishing.dialog.FishInfoDialog
import dev.slne.surf.fishing.fish.FishableFish
import dev.slne.surf.fishing.fish.Fishes
import io.papermc.paper.dialog.Dialog
import net.kyori.adventure.text.Component.text

object FishDialog {
    fun create(data: FishDialogData): Dialog = dialog {
        val searchQuery = data.searchQuery
        var fishSequence = Fishes.entries.asSequence().map { it.fish }

        if (searchQuery != null) {
            fishSequence = fishSequence.filter { fish ->
                val fishName = fish.displayName.plain()

                fishName.contains(searchQuery, ignoreCase = true)
            }
        }

        val actionButtons = fishSequence.sortedBy { fish ->
            fish.displayName.plain()
        }.map {
            createActionButton(it, data)
        }.toList()

        base {
            title {
                primary("Fische")
            }

            body {
                plainMessage {
                    if (searchQuery != null) {
                        primary("Suchergebnisse für: ")
                        variableValue(searchQuery)
                    } else {
                        primary("Alle verfügbaren Fische:")
                    }
                }
            }
        }

        type {
            if (actionButtons.isNotEmpty()) {
                multiAction(actionButtons) {
                    columns(1)
                    exitAction(createBackButton())
                }
            } else {
                notice(createBackButton())
            }
        }
    }

    private fun createBackButton() = actionButton {
        label(text("Schließen"))

        action {
            playerCallback {
                it.closeDialog()
            }
        }
    }

    private fun createActionButton(
        fish: FishableFish,
        data: FishDialogData
    ) = actionButton {
        val fishName = fish.displayName.plain()

        label(text(fishName))
        tooltip {
            spacer("Klicke, um Informationen über ")
            variableValue(fishName)
            spacer(" zu erhalten.")
        }

        action {
            playerCallback {
                it.showDialog(FishInfoDialog.create(fish, data, { player, data ->
                    player.showDialog(create(data))
                }))
            }
        }
    }
}