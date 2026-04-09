@file:Suppress("UnstableApiUsage")

package dev.slne.surf.fishing.fish

import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.fishing.condition.conditions.EnvironmentCondition
import dev.slne.surf.fishing.condition.conditions.HumidityCondition
import dev.slne.surf.fishing.condition.conditions.TemperatureCondition
import dev.slne.surf.fishing.condition.conditions.WaterDepthCondition
import dev.slne.surf.fishing.condition.conditions.time.DayCondition
import dev.slne.surf.fishing.condition.conditions.time.NightCondition
import dev.slne.surf.fishing.condition.conditions.weather.WeatherTypeCondition
import dev.slne.surf.fishing.utils.Humidity
import dev.slne.surf.fishing.utils.Temperature
import dev.slne.surf.fishing.utils.WeatherType
import org.bukkit.World
import org.bukkit.inventory.ItemType

enum class OverworldFishes(
    override val fish: FishableFish,
    override val defaultFish: Boolean = false,
) : FishEntry {
    // ========================================================================
    // COMMON — default fish (always catchable in overworld)
    // ========================================================================

    KABELJAU(fishableFish {
        name = "Kabeljau"
        cleverName = "Gadus morhua"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }, true),

    LACHS(fishableFish {
        name = "Lachs"
        cleverName = "Salmo salar"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }, true),

    HERING(fishableFish {
        name = "Hering"
        cleverName = "Clupea harengus"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }, true),

    MAKRELE(fishableFish {
        name = "Makrele"
        cleverName = "Scomber scombrus"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }, true),

    SARDINE(fishableFish {
        name = "Sardine"
        cleverName = "Sardina pilchardus"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }, true),

    FORELLE(fishableFish {
        name = "Forelle"
        cleverName = "Salmo trutta"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }, true),

    // ========================================================================
    // COMMON — with time/temperature conditions
    // ========================================================================

    BARSCH(fishableFish {
        name = "Barsch"
        cleverName = "Perca fluviatilis"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(DayCondition.fromObject(true))
    }),

    KARPFEN(fishableFish {
        name = "Karpfen"
        cleverName = "Cyprinus carpio"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(DayCondition.fromObject(true))
        addCondition(TemperatureCondition.fromObject(Temperature.TEMPERATE))
    }),

    WELS(fishableFish {
        name = "Wels"
        cleverName = "Silurus glanis"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(NightCondition.fromObject(true))
    }),

    ZANDER(fishableFish {
        name = "Zander"
        cleverName = "Sander lucioperca"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(NightCondition.fromObject(true))
    }),

    // ========================================================================
    // UNCOMMON
    // ========================================================================

    THUNFISCH(fishableFish {
        name = "Thunfisch"
        cleverName = "Thunnus thynnus"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    DORADE(fishableFish {
        name = "Dorade"
        cleverName = "Sparus aurata"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.WARM))
    }),

    STINT(fishableFish {
        name = "Stint"
        cleverName = "Osmerus eperlanus"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.COLD))
    }),

    AESCHE(fishableFish {
        name = "Äsche"
        cleverName = "Thymallus thymallus"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.COLD))
    }),

    ROTBARSCH(fishableFish {
        name = "Rotbarsch"
        cleverName = "Sebastes marinus"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    SCHOLLE(fishableFish {
        name = "Scholle"
        cleverName = "Pleuronectes platessa"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    FLUNDER(fishableFish {
        name = "Flunder"
        cleverName = "Platichthys flesus"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    BRASSE(fishableFish {
        name = "Brasse"
        cleverName = "Abramis brama"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(DayCondition.fromObject(true))
    }),

    REGENFISCH(fishableFish {
        name = "Regenfisch"
        cleverName = "Gadus pluvia"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.RAIN))
    }),

    STURMFISCH(fishableFish {
        name = "Sturmfisch"
        cleverName = "Tempestas piscis"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.THUNDER))
    }),

    // ========================================================================
    // RARE
    // ========================================================================

    SCHWERTFISCH(fishableFish {
        name = "Schwertfisch"
        cleverName = "Xiphias gladius"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    HECHT(fishableFish {
        name = "Hecht"
        cleverName = "Esox lucius"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(NightCondition.fromObject(true))
    }),

    SEEBARSCH(fishableFish {
        name = "Seebarsch"
        cleverName = "Dicentrarchus labrax"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    STEINBUTT(fishableFish {
        name = "Steinbutt"
        cleverName = "Scophthalmus maximus"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    HEILBUTT(fishableFish {
        name = "Heilbutt"
        cleverName = "Hippoglossus hippoglossus"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.COLD))
    }),

    TINTENFISCH(fishableFish {
        name = "Tintenfisch"
        cleverName = "Loligo vulgaris"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(NightCondition.fromObject(true))
    }),

    MONDFISCH(fishableFish {
        name = "Mondfisch"
        cleverName = "Mola mola"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(DayCondition.fromObject(true))
    }),

    FEUERFISCH(fishableFish {
        name = "Feuerfisch"
        cleverName = "Pterois volitans"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.WARM))
    }),

    WUESTENFISCH(fishableFish {
        name = "Wüstenfisch"
        cleverName = "Aridus piscis"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.HOT))
        addCondition(HumidityCondition.fromObject(Humidity.ARID))
    }),

    TROPENFISCH(fishableFish {
        name = "Tropenfisch"
        cleverName = "Tropicalis piscis"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.WARM))
        addCondition(HumidityCondition.fromObject(Humidity.HUMID))
    }),

    EISFISCH(fishableFish {
        name = "Eisfisch"
        cleverName = "Glacialis piscis"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.FREEZING))
    }),

    DSCHUNGELFISCH(fishableFish {
        name = "Dschungelfisch"
        cleverName = "Silva piscis"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.WARM))
        addCondition(HumidityCondition.fromObject(Humidity.WET))
    }),

    // ========================================================================
    // EPIC
    // ========================================================================

    GLITZERFISCH(fishableFish {
        name = "Glitzerfisch"
        cleverName = "Splendidus piscis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(DayCondition.fromObject(true))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.CLEAR))
    }),

    SCHATTENFISCH(fishableFish {
        name = "Schattenfisch"
        cleverName = "Umbra piscis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(NightCondition.fromObject(true))
    }),

    TIEFSEEFISCH(fishableFish {
        name = "Tiefseefisch"
        cleverName = "Abyssus piscis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(WaterDepthCondition.fromRange(10..255))
    }),

    STURMJAEGER(fishableFish {
        name = "Sturmjäger"
        cleverName = "Venator tempestatis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.THUNDER))
    }),

    NEBELFORELLE(fishableFish {
        name = "Nebelforelle"
        cleverName = "Nebula salmo"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.RAIN))
        addCondition(NightCondition.fromObject(true))
    }),

    // ========================================================================
    // LEGENDARY
    // ========================================================================

    LEVIATHAN(fishableFish {
        name = "Leviathan"
        cleverName = "Leviathan oceanus"
        rarity = Rarity.LEGENDARY
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    GOLDFISCH(fishableFish {
        name = "Goldfisch"
        cleverName = "Carassius auratus"
        rarity = Rarity.LEGENDARY
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(DayCondition.fromObject(true))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.CLEAR))
    }),

    PHANTOMFISCH(fishableFish {
        name = "Phantomfisch"
        cleverName = "Phantasma piscis"
        rarity = Rarity.LEGENDARY
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(NightCondition.fromObject(true))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.THUNDER))
    }),

    // ========================================================================
    // MYTHIC
    // ========================================================================

    SEELENFISCH(fishableFish {
        name = "Seelenfisch"
        cleverName = "Anima piscis"
        rarity = Rarity.MYTHIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(NightCondition.fromObject(true))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.THUNDER))
    }),

    URZEITFISCH(fishableFish {
        name = "Urzeitfisch"
        cleverName = "Antiquus piscis"
        rarity = Rarity.MYTHIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(WaterDepthCondition.fromRange(20..255))
    });
}

