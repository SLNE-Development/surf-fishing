package dev.slne.surf.fishing.fish.utils

import dev.slne.surf.surfapi.core.api.messages.Colors
import dev.slne.surf.surfapi.core.api.messages.adventure.buildText
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.TextColor

enum class FishRarity(
    val rawName: String,
    val displayName: Component,
    val color: TextColor
) {

    COMMON(
        "Gewöhnlich",
        buildText {
            spacer("Gewöhnlich")
        },
        Colors.SPACER
    ),
    UNCOMMON(
        "Ungewöhnlich",
        buildText {
            info("Ungewöhnlich")
        },
        Colors.INFO
    ),
    RARE(
        "Selten",
        buildText {
            warning("Selten")
        },
        Colors.WARNING
    ),
    EPIC(
        "Episch",
        buildText {
            primary("Episch")
        },
        Colors.PRIMARY
    ),
    LEGENDARY(
        "Legendär",
        buildText {
            error("Legendär")
        },
        Colors.ERROR
    );

}