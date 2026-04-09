@file:Suppress("UnstableApiUsage")

package dev.slne.surf.fishing.dialog.query

import dev.slne.surf.api.core.font.toSmallCaps
import dev.slne.surf.api.core.messages.adventure.appendNewline
import dev.slne.surf.api.core.messages.adventure.plain
import dev.slne.surf.api.paper.dialog.base
import dev.slne.surf.api.paper.dialog.builder.actionButton
import dev.slne.surf.api.paper.dialog.dialog
import dev.slne.surf.api.paper.dialog.type
import dev.slne.surf.fishing.dialog.FishInfoDialog
import dev.slne.surf.fishing.fish.FishableFish
import dev.slne.surf.fishing.fish.Fishes
import dev.slne.surf.fishing.utils.Humidity
import dev.slne.surf.fishing.utils.Temperature
import dev.slne.surf.fishing.utils.WeatherType
import io.papermc.paper.dialog.Dialog
import net.kyori.adventure.text.Component.text

object QueryDialog {
    fun create(data: QueryDialogData): Dialog = dialog {
        val location = data.location
        val searchQuery = data.searchQuery

        val world = location.world
        val biome = world.getBiome(location)
        val temperature = Temperature.fromLocation(location)
        val humidity = Humidity.fromLocation(location)
        val time = world.time
        val isDay = world.isDayTime
        val weatherType = WeatherType.fromLocation(location)
        val weatherDuration = when (weatherType) {
            WeatherType.CLEAR -> world.clearWeatherDuration
            WeatherType.RAIN -> world.weatherDuration
            WeatherType.THUNDER -> world.thunderDuration
        }

        // Filter fish that meet conditions at this location
        var fishSequence = Fishes.entries.asSequence()
            .filter { it.fish.meetsConditions(location) }
            .map { it.fish }

        if (searchQuery != null) {
            fishSequence = fishSequence.filter { fish ->
                fish.displayName.plain().contains(searchQuery, ignoreCase = true)
            }
        }

        val actionButtons = fishSequence.sortedBy { fish ->
            fish.displayName.plain()
        }.map {
            createFishButton(it, data)
        }.toList()

        base {
            title {
                primary("Query")
            }

            body {
                plainMessage {
                    primary("Standort: ".toSmallCaps())
                    variableValue("${location.blockX}, ${location.blockY}, ${location.blockZ}")
                    appendNewline(2)

                    variableKey("Biom: ".toSmallCaps())
                    variableValue(biome.key.asString())
                    appendNewline()

                    variableKey("Temperatur: ".toSmallCaps())
                    variableValue(temperature.displayName)
                    appendNewline()

                    variableKey("Feuchtigkeit: ".toSmallCaps())
                    variableValue(humidity.displayName)
                    appendNewline()

                    variableKey("Tageszeit: ".toSmallCaps())
                    variableValue(if (isDay) "Tag" else "Nacht")
                    spacer(" ($time)")
                    appendNewline()

                    variableKey("Wetter: ".toSmallCaps())
                    variableValue(weatherType.displayName)
                    spacer(" (${weatherDuration}t)")
                    appendNewline(2)

                    if (searchQuery != null) {
                        primary("Fangbare Fische für: ".toSmallCaps())
                        variableValue(searchQuery)
                    } else {
                        primary("Fangbare Fische: ".toSmallCaps())
                        variableValue("${actionButtons.size}")
                    }
                }
            }
        }

        type {
            if (actionButtons.isNotEmpty()) {
                multiAction(actionButtons) {
                    columns(1)
                    exitAction(createCloseButton())
                }
            } else {
                notice(createCloseButton())
            }
        }
    }

    private fun createCloseButton() = actionButton {
        label(text("Schließen"))

        action {
            playerCallback {
                it.closeDialog()
            }
        }
    }

    private fun createFishButton(
        fish: FishableFish,
        data: QueryDialogData,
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
                it.showDialog(FishInfoDialog.create(fish, data) { player, queryData ->
                    player.showDialog(create(queryData))
                })
            }
        }
    }
}

