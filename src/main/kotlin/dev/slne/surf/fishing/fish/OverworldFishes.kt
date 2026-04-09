@file:Suppress("UnstableApiUsage")

package dev.slne.surf.fishing.fish

import dev.slne.surf.api.core.rarity.Rarity
import dev.slne.surf.fishing.condition.conditions.BiomeCondition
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
import org.bukkit.block.Biome
import org.bukkit.inventory.ItemType

enum class OverworldFishes(
    override val fish: FishableFish,
    override val defaultFish: Boolean = false,
) : FishEntry {
    // ========================================================================
    // COMMON — default fish (always catchable in overworld)
    // ========================================================================

    COD(fishableFish {
        name = "Kabeljau"
        cleverName = "Gadus morhua"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }, true),

    SALMON(fishableFish {
        name = "Lachs"
        cleverName = "Salmo salar"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }, true),

    HERRING(fishableFish {
        name = "Hering"
        cleverName = "Clupea harengus"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }, true),

    MACKEREL(fishableFish {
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

    TROUT(fishableFish {
        name = "Forelle"
        cleverName = "Salmo trutta"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }, true),

    // ========================================================================
    // COMMON — with time/temperature conditions
    // ========================================================================

    PERCH(fishableFish {
        name = "Barsch"
        cleverName = "Perca fluviatilis"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(DayCondition.fromObject(true))
    }),

    CARP(fishableFish {
        name = "Karpfen"
        cleverName = "Cyprinus carpio"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.RIVER))
        addCondition(DayCondition.fromObject(true))
        addCondition(TemperatureCondition.fromObject(Temperature.TEMPERATE))
    }),

    CATFISH(fishableFish {
        name = "Wels"
        cleverName = "Silurus glanis"
        rarity = Rarity.COMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.SWAMP))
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

    TUNA(fishableFish {
        name = "Thunfisch"
        cleverName = "Thunnus thynnus"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    GILT_HEAD_BREAM(fishableFish {
        name = "Dorade"
        cleverName = "Sparus aurata"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.WARM))
    }),

    SMELT(fishableFish {
        name = "Stint"
        cleverName = "Osmerus eperlanus"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.COLD))
    }),

    GRAYLING(fishableFish {
        name = "Äsche"
        cleverName = "Thymallus thymallus"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(TemperatureCondition.fromObject(Temperature.COLD))
    }),

    REDFISH(fishableFish {
        name = "Rotbarsch"
        cleverName = "Sebastes marinus"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    PLAICE(fishableFish {
        name = "Scholle"
        cleverName = "Pleuronectes platessa"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    FLOUNDER(fishableFish {
        name = "Flunder"
        cleverName = "Platichthys flesus"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
    }),

    BREAM(fishableFish {
        name = "Brasse"
        cleverName = "Abramis brama"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(DayCondition.fromObject(true))
    }),

    RAIN_FISH(fishableFish {
        name = "Regenfisch"
        cleverName = "Gadus pluvia"
        rarity = Rarity.UNCOMMON
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.RAIN))
    }),

    STORM_FISH(fishableFish {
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

    SWORDFISH(fishableFish {
        name = "Schwertfisch"
        cleverName = "Xiphias gladius"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.WARM_OCEAN))
    }),

    PIKE(fishableFish {
        name = "Hecht"
        cleverName = "Esox lucius"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.RIVER))
        addCondition(NightCondition.fromObject(true))
    }),

    SEA_BASS(fishableFish {
        name = "Seebarsch"
        cleverName = "Dicentrarchus labrax"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.OCEAN))
    }),

    TURBOT(fishableFish {
        name = "Steinbutt"
        cleverName = "Scophthalmus maximus"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.COLD_OCEAN))
    }),

    HALIBUT(fishableFish {
        name = "Heilbutt"
        cleverName = "Hippoglossus hippoglossus"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.FROZEN_OCEAN))
        addCondition(TemperatureCondition.fromObject(Temperature.COLD))
    }),

    SQUID(fishableFish {
        name = "Tintenfisch"
        cleverName = "Loligo vulgaris"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.DEEP_OCEAN))
        addCondition(NightCondition.fromObject(true))
    }),

    OCEAN_SUNFISH(fishableFish {
        name = "Mondfisch"
        cleverName = "Mola mola"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.LUKEWARM_OCEAN))
        addCondition(DayCondition.fromObject(true))
    }),

    LIONFISH(fishableFish {
        name = "Feuerfisch"
        cleverName = "Pterois volitans"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.WARM_OCEAN))
        addCondition(TemperatureCondition.fromObject(Temperature.WARM))
    }),

    DESERT_FISH(fishableFish {
        name = "Wüstenfisch"
        cleverName = "Aridus piscis"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.DESERT))
        addCondition(TemperatureCondition.fromObject(Temperature.HOT))
        addCondition(HumidityCondition.fromObject(Humidity.ARID))
    }),

    TROPICAL_FISH(fishableFish {
        name = "Tropenfisch"
        cleverName = "Tropicalis piscis"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.WARM_OCEAN))
        addCondition(TemperatureCondition.fromObject(Temperature.WARM))
        addCondition(HumidityCondition.fromObject(Humidity.HUMID))
    }),

    ICEFISH(fishableFish {
        name = "Eisfisch"
        cleverName = "Glacialis piscis"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.FROZEN_RIVER))
        addCondition(TemperatureCondition.fromObject(Temperature.FREEZING))
    }),

    JUNGLE_FISH(fishableFish {
        name = "Dschungelfisch"
        cleverName = "Silva piscis"
        rarity = Rarity.RARE
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.JUNGLE))
        addCondition(TemperatureCondition.fromObject(Temperature.WARM))
        addCondition(HumidityCondition.fromObject(Humidity.WET))
    }),

    // ========================================================================
    // EPIC
    // ========================================================================

    GLITTER_FISH(fishableFish {
        name = "Glitzerfisch"
        cleverName = "Splendidus piscis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(DayCondition.fromObject(true))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.CLEAR))
    }),

    SHADOW_FISH(fishableFish {
        name = "Schattenfisch"
        cleverName = "Umbra piscis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(NightCondition.fromObject(true))
    }),

    DEEP_SEA_FISH(fishableFish {
        name = "Tiefseefisch"
        cleverName = "Abyssus piscis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.DEEP_OCEAN))
        addCondition(WaterDepthCondition.fromRange(10..255))
    }),

    STORM_HUNTER(fishableFish {
        name = "Sturmjäger"
        cleverName = "Venator tempestatis"
        rarity = Rarity.EPIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.THUNDER))
    }),

    MIST_TROUT(fishableFish {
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
        addCondition(BiomeCondition.fromObject(Biome.DEEP_OCEAN))
    }),

    GOLDFISH(fishableFish {
        name = "Goldfisch"
        cleverName = "Carassius auratus"
        rarity = Rarity.LEGENDARY
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.RIVER))
        addCondition(DayCondition.fromObject(true))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.CLEAR))
    }),

    PHANTOM_FISH(fishableFish {
        name = "Phantomfisch"
        cleverName = "Phantasma piscis"
        rarity = Rarity.LEGENDARY
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.MUSHROOM_FIELDS))
        addCondition(NightCondition.fromObject(true))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.THUNDER))
    }),

    // ========================================================================
    // MYTHIC
    // ========================================================================

    SOUL_FISH(fishableFish {
        name = "Seelenfisch"
        cleverName = "Anima piscis"
        rarity = Rarity.MYTHIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.DEEP_DARK))
        addCondition(NightCondition.fromObject(true))
        addCondition(WeatherTypeCondition.fromObject(WeatherType.THUNDER))
    }),

    ANCIENT_FISH(fishableFish {
        name = "Urzeitfisch"
        cleverName = "Antiquus piscis"
        rarity = Rarity.MYTHIC
        itemStack(ItemType.COD) {}
        addCondition(EnvironmentCondition.fromObject(World.Environment.NORMAL))
        addCondition(BiomeCondition.fromObject(Biome.DEEP_OCEAN))
        addCondition(WaterDepthCondition.fromRange(20..255))
    });
}

