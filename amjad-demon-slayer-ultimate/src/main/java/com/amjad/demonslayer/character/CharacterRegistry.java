package com.amjad.demonslayer.character;

import com.amjad.demonslayer.ability.AbilityDefinition;
import com.amjad.demonslayer.ability.AbilityEffectType;

import java.util.*;

public class CharacterRegistry {
    private static final Map<String, CharacterDefinition> BY_ID = new LinkedHashMap<>();
    private static final Map<String, CharacterDefinition> BY_SWORD_ID = new HashMap<>();

    static {
        register(new CharacterDefinition(
            "kokushibo", "Kokushibo", CharacterFaction.DEMON, "Moon Breathing",
            "kokushibo_sword", "Kyokusei Flesh Blade", WeaponArchetype.FLESH_KATANA,
            0xFF7B2CBF, 0xFF240046, 0xFFE0AAFF, 0xFF3B185F,
            12.0f, 0.08f, 140,
            Arrays.asList(
            new AbilityDefinition("Dark Moon, Evening Palace", AbilityEffectType.SLASH_WAVE, 6.0f, 22, 10.0f, "Wide crescent moon slash releasing sweeping purple arc."),
            new AbilityDefinition("Pearl Flower Moongazing", AbilityEffectType.MULTI_SLASH, 8.0f, 30, 13.0f, "Rapid flurry of vertical and horizontal crescent blades."),
            new AbilityDefinition("Loathsome Moon, Chains", AbilityEffectType.AOE_BURST, 11.0f, 38, 16.0f, "Circular ring of chaotic miniature moon blades around caster."),
            new AbilityDefinition("Moonbow, Half Moon", AbilityEffectType.ULTIMATE_STORM, 22.0f, 75, 26.0f, "Colossal barrage of sweeping crescent waves shredding all nearby foes.")
            ),
            "Activates Transparent World aura and lengthens flesh blade visual effects (Six-Eye Demon Mark glow)."
        ));
        register(new CharacterDefinition(
            "muzan", "Muzan Kibutsuji", CharacterFaction.DEMON, "Biokinesis & Demon Blood",
            "muzan_blade", "Crimson Biokinesis Whip", WeaponArchetype.WHIP_BLADE,
            0xFFB5171E, 0xFF1A0B0E, 0xFFFF4D6D, 0xFF1C1C22,
            12.5f, 0.09f, 150,
            Arrays.asList(
            new AbilityDefinition("Blood Lash", AbilityEffectType.SLASH_WAVE, 5.0f, 20, 10.5f, "Long-range crimson whip sweep piercing targets."),
            new AbilityDefinition("Cell Rupture", AbilityEffectType.POISON_STRIKE, 8.0f, 28, 12.0f, "Infectious demon blood strike applying Wither/Poison."),
            new AbilityDefinition("Regenerative Core", AbilityEffectType.HEAL_BUFF, 12.0f, 35, 0.0f, "Rapid cellular regeneration restoring health and resistance."),
            new AbilityDefinition("Black Blood, Brambles", AbilityEffectType.ULTIMATE_STORM, 24.0f, 80, 28.0f, "Erupting cage of crimson flesh spikes and shockwaves.")
            ),
            "Shifts into Combat Demon Form with crimson biokinetic aura and heightened regeneration."
        ));
        register(new CharacterDefinition(
            "tanjiro", "Tanjiro Kamado", CharacterFaction.SLAYER, "Sun & Water Breathing",
            "tanjiro_sword", "Black Sun-Water Nichirin", WeaponArchetype.KATANA,
            0xFFE85D04, 0xFF023E8A, 0xFFFFBA08, 0xFF1B9E77,
            9.5f, 0.06f, 120,
            Arrays.asList(
            new AbilityDefinition("Water Surface Slash", AbilityEffectType.SLASH_WAVE, 4.5f, 16, 8.5f, "Focused horizontal water arc slicing enemies ahead."),
            new AbilityDefinition("Water Wheel", AbilityEffectType.DASH_STRIKE, 6.5f, 22, 10.0f, "Acrobatic spinning leap slashing through targets."),
            new AbilityDefinition("Hinokami Kagura: Dance", AbilityEffectType.FLAME_ARC, 9.0f, 32, 14.5f, "High-power solar flame arc igniting enemies."),
            new AbilityDefinition("Thirteenth Form: Solar Ring", AbilityEffectType.ULTIMATE_STORM, 20.0f, 68, 24.0f, "Continuous burning circle of Sun Breathing slashes.")
            ),
            "Awakens Demon Slayer Mark and transitions blade aura from Water blue to Solar crimson."
        ));
        register(new CharacterDefinition(
            "nezuko", "Nezuko Kamado", CharacterFaction.DEMON, "Blood Demon Art: Exploding Blood",
            "nezuko_claws", "Exploding Blood Claws", WeaponArchetype.CLAW,
            0xFFFF5D8F, 0xFF2B0918, 0xFFFFC2D4, 0xFFF497B6,
            8.5f, 0.09f, 115,
            Arrays.asList(
            new AbilityDefinition("Crimson Kick", AbilityEffectType.DASH_STRIKE, 4.5f, 16, 8.5f, "Explosive forward lunge kick launching foes back."),
            new AbilityDefinition("Exploding Blood", AbilityEffectType.FLAME_ARC, 7.0f, 24, 11.5f, "Ignites pink demon flames that hurt hostile mobs."),
            new AbilityDefinition("Demon Growth", AbilityEffectType.HEAL_BUFF, 12.0f, 30, 0.0f, "Boosts strength, speed, and rapid regeneration."),
            new AbilityDefinition("Pyrokinetic Blossom", AbilityEffectType.ULTIMATE_STORM, 19.0f, 62, 22.0f, "Burst of pink cleansing demon fire in a wide radius.")
            ),
            "Awakened Horned Demon Form with vine-like markings and fiery pink aura."
        ));
        register(new CharacterDefinition(
            "zenitsu", "Zenitsu Agatsuma", CharacterFaction.SLAYER, "Thunder Breathing",
            "zenitsu_sword", "Golden Lightning Nichirin", WeaponArchetype.KATANA,
            0xFFFFD60A, 0xFF3D2C00, 0xFFFFF3B0, 0xFFF9C74F,
            9.0f, 0.14f, 110,
            Arrays.asList(
            new AbilityDefinition("Thunderclap and Flash", AbilityEffectType.LIGHTNING_DASH, 4.5f, 18, 10.5f, "Blink-speed dash striking everything along the path."),
            new AbilityDefinition("Sixfold Flash", AbilityEffectType.MULTI_SLASH, 8.0f, 28, 12.5f, "Chain of rapid lightning strikes around target."),
            new AbilityDefinition("Heat Lightning", AbilityEffectType.LIGHTNING_STRIKE, 9.5f, 30, 14.0f, "Calls down a targeted thunderbolt on nearest enemy."),
            new AbilityDefinition("Flaming Thunder God", AbilityEffectType.ULTIMATE_STORM, 21.0f, 72, 26.0f, "Massive golden dragon dash unleashing lightning storms.")
            ),
            "Unconscious Focus State emitting crackling golden sparks and extreme dash speed."
        ));
        register(new CharacterDefinition(
            "inosuke", "Inosuke Hashibira", CharacterFaction.SLAYER, "Beast Breathing",
            "inosuke_sword", "Serrated Beast Nichirin", WeaponArchetype.SERRATED,
            0xFF4895EF, 0xFF1D2D44, 0xFFA9D6E5, 0xFF6C584C,
            9.5f, 0.1f, 115,
            Arrays.asList(
            new AbilityDefinition("First Fang: Pierce", AbilityEffectType.DASH_STRIKE, 4.5f, 16, 9.0f, "Fierce twin thrust forward breaking enemy guards."),
            new AbilityDefinition("Second Fang: Slice", AbilityEffectType.MULTI_SLASH, 6.5f, 22, 10.5f, "X-shaped serrated slash cleaving foes."),
            new AbilityDefinition("Seventh Form: Spatial Awareness", AbilityEffectType.HEAL_BUFF, 12.0f, 26, 0.0f, "Heightens senses, speed, and enemy detection glow."),
            new AbilityDefinition("Tenth Fang: Whirling Fangs", AbilityEffectType.ULTIMATE_STORM, 18.0f, 58, 21.0f, "Spinning vortex of serrated blades tossing enemies back.")
            ),
            "Wild Boar Frenzy aura with increased attack ferocity and knockback."
        ));
        register(new CharacterDefinition(
            "rengoku", "Kyojuro Rengoku", CharacterFaction.SLAYER, "Flame Breathing",
            "rengoku_sword", "Flame Hashira Nichirin", WeaponArchetype.KATANA,
            0xFFF77F00, 0xFF540B0E, 0xFFFCBF49, 0xFFFFFFFF,
            11.0f, 0.07f, 130,
            Arrays.asList(
            new AbilityDefinition("Unknowing Fire", AbilityEffectType.DASH_STRIKE, 5.0f, 20, 11.0f, "Blazing forward charge engulfing targets in flame."),
            new AbilityDefinition("Rising Scorching Sun", AbilityEffectType.FLAME_ARC, 6.5f, 24, 12.5f, "Rising vertical wheel of fire launching enemies upward."),
            new AbilityDefinition("Flame Tiger", AbilityEffectType.SLASH_WAVE, 10.0f, 34, 15.5f, "Roaring tiger-shaped wave of intense fire."),
            new AbilityDefinition("Ninth Form: Rengoku", AbilityEffectType.ULTIMATE_STORM, 22.0f, 74, 27.0f, "Devastating dragon-flame meteor dash and inferno burst.")
            ),
            "Ignites full Flame Hashira spirit aura with continuous ember trails."
        ));
        register(new CharacterDefinition(
            "giyu", "Giyu Tomioka", CharacterFaction.SLAYER, "Water Breathing",
            "giyu_sword", "Water Hashira Nichirin", WeaponArchetype.KATANA,
            0xFF0077B6, 0xFF03045E, 0xFF90E0EF, 0xFF6A040F,
            10.0f, 0.07f, 125,
            Arrays.asList(
            new AbilityDefinition("Striking Tide", AbilityEffectType.MULTI_SLASH, 5.0f, 18, 9.5f, "Flowing succession of curving water slashes."),
            new AbilityDefinition("Water Basin", AbilityEffectType.AOE_BURST, 8.0f, 26, 12.0f, "Circular water ring knocking back attackers."),
            new AbilityDefinition("Constant Flux", AbilityEffectType.DASH_STRIKE, 10.0f, 34, 14.5f, "Dragon-like spiraling water dash with high power."),
            new AbilityDefinition("Eleventh Form: Dead Calm", AbilityEffectType.HEAL_BUFF, 18.0f, 48, 0.0f, "Extreme defensive lull granting Resistance IV and deflecting blows.")
            ),
            "Activates serene Water Hashira calm aura and Demon Slayer Mark."
        ));
        register(new CharacterDefinition(
            "shinobu", "Shinobu Kocho", CharacterFaction.SLAYER, "Insect Breathing",
            "shinobu_sword", "Wisteria Stinger Nichirin", WeaponArchetype.STINGER,
            0xFF9D4EDD, 0xFF240046, 0xFFFF85A1, 0xFFF1FAEE,
            8.0f, 0.13f, 120,
            Arrays.asList(
            new AbilityDefinition("Butterfly Dance: Caprice", AbilityEffectType.DASH_STRIKE, 4.5f, 16, 8.0f, "Swift leaping stinger strike injecting poison."),
            new AbilityDefinition("Bee Sting: True Flutter", AbilityEffectType.POISON_STRIKE, 6.5f, 22, 10.0f, "High-velocity piercing thrust with potent toxin."),
            new AbilityDefinition("Dragonfly Dance", AbilityEffectType.MULTI_SLASH, 8.5f, 28, 11.5f, "Six rapid toxin-laced thrusts in quick succession."),
            new AbilityDefinition("Centipede Dance: Hundred-Legged", AbilityEffectType.ULTIMATE_STORM, 19.0f, 64, 21.0f, "Blinding zigzag barrage coating targets in wisteria venom.")
            ),
            "Butterfly wing particle aura with elevated agility and jump boost."
        ));
        register(new CharacterDefinition(
            "sanemi", "Sanemi Shinazugawa", CharacterFaction.SLAYER, "Wind Breathing",
            "sanemi_sword", "Wind Hashira Nichirin", WeaponArchetype.KATANA,
            0xFF2D6A4F, 0xFF081C15, 0xFF95D5B2, 0xFFFFFFFF,
            11.0f, 0.11f, 130,
            Arrays.asList(
            new AbilityDefinition("Dust Whirlwind Cutter", AbilityEffectType.DASH_STRIKE, 4.5f, 18, 10.5f, "Forward cyclone dash carving through enemies."),
            new AbilityDefinition("Claws-Purifying Wind", AbilityEffectType.SLASH_WAVE, 7.0f, 26, 13.0f, "Four claw-like wind waves slicing outward."),
            new AbilityDefinition("Gale, Sudden Gusts", AbilityEffectType.AOE_BURST, 10.0f, 34, 15.0f, "Explosive air burst hurling nearby foes away."),
            new AbilityDefinition("Idaten Typhoon", AbilityEffectType.ULTIMATE_STORM, 21.0f, 70, 25.0f, "Massive raging wind vortex decimating the battlefield.")
            ),
            "Activates ferocious Wind Hashira Mark and swirling emerald gales."
        ));
        register(new CharacterDefinition(
            "obanai", "Obanai Iguro", CharacterFaction.SLAYER, "Serpent Breathing",
            "obanai_sword", "Serpent Curved Nichirin", WeaponArchetype.WAVED,
            0xFF6C757D, 0xFF1A1A2E, 0xFF4CC9F0, 0xFFE9ECEF,
            10.0f, 0.1f, 125,
            Arrays.asList(
            new AbilityDefinition("Winding Serpent Slash", AbilityEffectType.SLASH_WAVE, 5.0f, 18, 9.5f, "Snaking curved wave bending through enemy lines."),
            new AbilityDefinition("Venom Fangs of the Narrow Head", AbilityEffectType.DASH_STRIKE, 7.0f, 24, 11.5f, "Curving blink strike to the target's blind spot."),
            new AbilityDefinition("Coil Choke", AbilityEffectType.AOE_BURST, 9.5f, 30, 13.5f, "Spiraling constrictor strike slowing and damaging foes."),
            new AbilityDefinition("Twin-Headed Reptile", AbilityEffectType.ULTIMATE_STORM, 20.0f, 66, 23.0f, "Dual slithering waves devastating a wide cone.")
            ),
            "Serpent Hashira Mark with twisting mist-grey sword arcs."
        ));
        register(new CharacterDefinition(
            "mitsuri", "Mitsuri Kanroji", CharacterFaction.SLAYER, "Love Breathing",
            "mitsuri_sword", "Love Whip-Blade Nichirin", WeaponArchetype.WHIP_BLADE,
            0xFFFF69B4, 0xFF3C1642, 0xFF9EF01A, 0xFFFFFFFF,
            9.5f, 0.11f, 125,
            Arrays.asList(
            new AbilityDefinition("Shivers of First Love", AbilityEffectType.DASH_STRIKE, 4.5f, 18, 9.5f, "Whip-like sweeping lunge across wide distance."),
            new AbilityDefinition("Love Pangs", AbilityEffectType.SLASH_WAVE, 7.0f, 24, 11.5f, "Arcing pink ribbon slashes hitting multiple targets."),
            new AbilityDefinition("Catlove Shower", AbilityEffectType.MULTI_SLASH, 9.5f, 32, 13.5f, "Acrobatic arched storm of rapid whip strikes."),
            new AbilityDefinition("Swaying Love, Wildclaw", AbilityEffectType.ULTIMATE_STORM, 19.5f, 65, 22.5f, "Twirling cyclone of elongated pink whip blades.")
            ),
            "Heart-shaped Love Hashira Mark with glowing rose ribbon trails."
        ));
        register(new CharacterDefinition(
            "muichiro", "Muichiro Tokito", CharacterFaction.SLAYER, "Mist Breathing",
            "muichiro_sword", "Mist Hashira Nichirin", WeaponArchetype.KATANA,
            0xFF48CAE4, 0xFF1D3557, 0xFFCAF0F8, 0xFF1B263B,
            10.0f, 0.12f, 125,
            Arrays.asList(
            new AbilityDefinition("Low Clouds, Distant Haze", AbilityEffectType.DASH_STRIKE, 4.5f, 16, 9.5f, "Quick straight thrust cloaked in mist."),
            new AbilityDefinition("Eight-Layered Mist", AbilityEffectType.MULTI_SLASH, 7.0f, 24, 11.5f, "Rapid layered slashes disrupting enemy timing."),
            new AbilityDefinition("Scattering Mist Splash", AbilityEffectType.AOE_BURST, 9.0f, 28, 12.5f, "Explosive mist cloud blinding and slowing foes."),
            new AbilityDefinition("Seventh Form: Obscuring Clouds", AbilityEffectType.ULTIMATE_STORM, 20.0f, 66, 23.0f, "Shifts speed inside thick mist for rapid invisible strikes.")
            ),
            "Cloud-marked Mist Hashira state with dense pale-blue shroud."
        ));
        register(new CharacterDefinition(
            "gyomei", "Gyomei Himejima", CharacterFaction.SLAYER, "Stone Breathing",
            "gyomei_flail", "Stone Hashira Flail-Axe", WeaponArchetype.FLAIL_AXE,
            0xFF8D99AE, 0xFF2B2D42, 0xFFEDF2F4, 0xFF556B2F,
            13.0f, 0.02f, 140,
            Arrays.asList(
            new AbilityDefinition("Serpentinite Bipolar", AbilityEffectType.SLASH_WAVE, 6.0f, 22, 12.5f, "Sweeping heavy chain-axe arc crushing armor."),
            new AbilityDefinition("Upper Smash", AbilityEffectType.AOE_BURST, 8.5f, 30, 15.0f, "Ground slam sending shockwave tremors outward."),
            new AbilityDefinition("Stone Skin", AbilityEffectType.HEAL_BUFF, 12.0f, 32, 0.0f, "Hardens defense with Resistance III and Knockback immunity."),
            new AbilityDefinition("Arcs of Justice", AbilityEffectType.ULTIMATE_STORM, 23.0f, 76, 28.0f, "Catastrophic spinning flail-and-axe barrage shattering terrain.")
            ),
            "Cracked-stone Hashira Mark granting immense toughness and earth particles."
        ));
        register(new CharacterDefinition(
            "akaza", "Akaza", CharacterFaction.DEMON, "Destructive Death (Soryu Martial Arts)",
            "akaza_gauntlets", "Destructive Death Gauntlets", WeaponArchetype.GAUNTLET,
            0xFF00B4D8, 0xFF1D2D44, 0xFFFF4D8D, 0xFF6A040F,
            11.0f, 0.12f, 135,
            Arrays.asList(
            new AbilityDefinition("Air Type", AbilityEffectType.SLASH_WAVE, 4.5f, 18, 10.5f, "Long-range invisible air cannon punches."),
            new AbilityDefinition("Disorder", AbilityEffectType.MULTI_SLASH, 7.0f, 26, 13.0f, "Blistering barrage of overlapping shockwave fists."),
            new AbilityDefinition("Compass Needle", AbilityEffectType.HEAL_BUFF, 12.0f, 30, 0.0f, "Deploys snowflake compass granting haste and strength."),
            new AbilityDefinition("Blue Silver Chaotic Afterglow", AbilityEffectType.ULTIMATE_STORM, 21.0f, 72, 26.0f, "Omni-directional storm of devastating air-pressure blows.")
            ),
            "Glowing blue Compass Needle aura beneath the player's feet."
        ));
        register(new CharacterDefinition(
            "doma", "Doma", CharacterFaction.DEMON, "Cryokinesis (Blood Demon Art)",
            "doma_fans", "Golden War Fans", WeaponArchetype.FAN,
            0xFF90E0EF, 0xFF03045E, 0xFFFFD166, 0xFF7F1D1D,
            10.5f, 0.08f, 135,
            Arrays.asList(
            new AbilityDefinition("Lotus Vines", AbilityEffectType.ICE_WAVE, 5.5f, 20, 10.0f, "Freezing frost vines slowing and damaging targets."),
            new AbilityDefinition("Freezing Clouds", AbilityEffectType.AOE_BURST, 8.5f, 28, 12.0f, "Chilling mist zone inflicting Slowness III and frost damage."),
            new AbilityDefinition("Barren Hanging Garden", AbilityEffectType.MULTI_SLASH, 10.0f, 32, 13.5f, "Flurry of fan-slashed ice arcs cutting enemies."),
            new AbilityDefinition("Rime - Water Lily Bodhisattva", AbilityEffectType.ULTIMATE_STORM, 23.0f, 76, 26.0f, "Towering ice blizzard freezing all nearby enemies.")
            ),
            "Surrounds player with shimmering lotus frost crystals and golden accents."
        ));
        register(new CharacterDefinition(
            "gyutaro", "Gyutaro", CharacterFaction.DEMON, "Blood Demon Art: Poison Blood Sickles",
            "gyutaro_sickle", "Flesh Blood Sickles", WeaponArchetype.SICKLE,
            0xFF38B000, 0xFF1B0B14, 0xFFC9184A, 0xFF2D3A3A,
            10.5f, 0.1f, 125,
            Arrays.asList(
            new AbilityDefinition("Flying Blood Sickles", AbilityEffectType.POISON_STRIKE, 5.0f, 18, 9.5f, "Hurls venomous crimson-green blades at targets."),
            new AbilityDefinition("Rampant Arc Rampage", AbilityEffectType.MULTI_SLASH, 7.5f, 26, 12.0f, "Sweeping barrage of poison-coated sickle slashes."),
            new AbilityDefinition("Blood Venom", AbilityEffectType.HEAL_BUFF, 12.0f, 28, 0.0f, "Grants toxic aura retaliating against melee attackers."),
            new AbilityDefinition("Rotating Circular Slashes", AbilityEffectType.ULTIMATE_STORM, 20.0f, 68, 24.0f, "Explosive 360-degree blood-blade maelstrom.")
            ),
            "Toxic crimson-green mist enveloping the sickles."
        ));
        register(new CharacterDefinition(
            "daki", "Daki", CharacterFaction.DEMON, "Blood Demon Art: Obi Sash Manipulation",
            "daki_obi", "Crimson Obi Sash Blade", WeaponArchetype.WHIP_BLADE,
            0xFFFF006E, 0xFF2B061E, 0xFF9EF01A, 0xFFD90429,
            9.5f, 0.11f, 120,
            Arrays.asList(
            new AbilityDefinition("Eight-Layered Obi Slash", AbilityEffectType.SLASH_WAVE, 5.0f, 18, 9.5f, "Wide layered silk slashes tearing forward."),
            new AbilityDefinition("Silk Whip Snare", AbilityEffectType.DASH_STRIKE, 7.0f, 24, 10.5f, "Pulls and lashes targets with sweeping obi ribbons."),
            new AbilityDefinition("Sash Barrier", AbilityEffectType.HEAL_BUFF, 11.0f, 26, 0.0f, "Protective silk wrap granting temporary Absorption."),
            new AbilityDefinition("Crimson Ribbon Storm", AbilityEffectType.ULTIMATE_STORM, 19.0f, 62, 22.0f, "Frenzied multi-directional obi assault.")
            ),
            "Floating glowing silk sashes encircling the character."
        ));
        register(new CharacterDefinition(
            "tengen", "Tengen Uzui", CharacterFaction.SLAYER, "Sound Breathing",
            "tengen_cleaver", "Twin Sound Cleavers", WeaponArchetype.CLEAVER,
            0xFFFF9F1C, 0xFF1A1A2E, 0xFFE63946, 0xFF1B263B,
            11.5f, 0.1f, 130,
            Arrays.asList(
            new AbilityDefinition("Roar", AbilityEffectType.AOE_BURST, 5.5f, 20, 11.0f, "Explosive downward cleaver slam blasting nearby foes."),
            new AbilityDefinition("Constant Resounding Slashes", AbilityEffectType.MULTI_SLASH, 8.0f, 28, 13.5f, "Spinning chained-cleaver explosions."),
            new AbilityDefinition("String Performance", AbilityEffectType.DASH_STRIKE, 10.0f, 34, 15.0f, "High-speed rhythmic charge through explosive beads."),
            new AbilityDefinition("Musical Score Finale", AbilityEffectType.ULTIMATE_STORM, 22.0f, 72, 25.0f, "Deafening symphony of thunderous explosive slashes.")
            ),
            "Sparkling golden-amber shinobi aura with explosive ring bursts."
        ));
        register(new CharacterDefinition(
            "genya", "Genya Shinazugawa", CharacterFaction.SLAYER, "Nichirin Shotgun & Demon Absorption",
            "genya_gunblade", "Nichirin Sawed-Off & Wakizashi", WeaponArchetype.GUNBLADE,
            0xFF5E548E, 0xFF1A1423, 0xFFE0B1CB, 0xFF5F0F40,
            9.5f, 0.08f, 120,
            Arrays.asList(
            new AbilityDefinition("Nichirin Buckshot", AbilityEffectType.SLASH_WAVE, 4.5f, 18, 10.0f, "Fires explosive spread blast straight ahead."),
            new AbilityDefinition("Hybrid Slash", AbilityEffectType.DASH_STRIKE, 6.5f, 22, 10.5f, "Lunging wakizashi strike boosted by demon vigor."),
            new AbilityDefinition("Demon Assimilation", AbilityEffectType.HEAL_BUFF, 12.0f, 30, 0.0f, "Temporarily gains demon regeneration and strength."),
            new AbilityDefinition("Bloodshot Volley", AbilityEffectType.ULTIMATE_STORM, 19.0f, 62, 22.0f, "Overcharged barrage of Nichirin shells and dark slashes.")
            ),
            "Shifts eyes black with yellow irises and emits purple hybrid aura."
        ));
        register(new CharacterDefinition(
            "kanao", "Kanao Tsuyuri", CharacterFaction.SLAYER, "Flower Breathing",
            "kanao_sword", "Petal Flower Nichirin", WeaponArchetype.KATANA,
            0xFFF497B6, 0xFF3C1642, 0xFFFFFFFF, 0xFFF8F9FA,
            9.5f, 0.11f, 120,
            Arrays.asList(
            new AbilityDefinition("Honorable Shadow Plum", AbilityEffectType.MULTI_SLASH, 5.0f, 18, 9.5f, "Graceful defensive flurry deflecting attacks."),
            new AbilityDefinition("Crimson Hanagoromo", AbilityEffectType.SLASH_WAVE, 7.0f, 24, 11.5f, "Single twisting petal-pink wave arc."),
            new AbilityDefinition("Whirling Peach", AbilityEffectType.DASH_STRIKE, 8.5f, 26, 12.0f, "Evading leap turning into a precision strike."),
            new AbilityDefinition("Equinoctial Vermilion Eye", AbilityEffectType.ULTIMATE_STORM, 21.0f, 66, 24.0f, "Hyper-perception state slowing perceived combat with rapid petals.")
            ),
            "Swirling sakura petals and luminous vermilion perception aura."
        ));
        register(new CharacterDefinition(
            "yoriichi", "Yoriichi Tsugikuni", CharacterFaction.SLAYER, "Sun Breathing (Original)",
            "yoriichi_sword", "Crimson Sun Nichirin", WeaponArchetype.KATANA,
            0xFFD00000, 0xFF370617, 0xFFFFBA08, 0xFF9D0208,
            14.0f, 0.13f, 160,
            Arrays.asList(
            new AbilityDefinition("Dance of the Sun", AbilityEffectType.FLAME_ARC, 4.5f, 20, 12.5f, "Radiant solar arc slicing cleanly through armor."),
            new AbilityDefinition("Clear Blue Sky", AbilityEffectType.MULTI_SLASH, 7.0f, 28, 15.0f, "360-degree blazing sun wheel incinerating foes."),
            new AbilityDefinition("Beneficent Radiance", AbilityEffectType.DASH_STRIKE, 9.0f, 32, 16.5f, "Spiraling solar leap obliterating everything in path."),
            new AbilityDefinition("Thirteenth Form: Origin Sun", AbilityEffectType.ULTIMATE_STORM, 22.0f, 80, 32.0f, "Unstoppable chain of twelve linked solar forms.")
            ),
            "Permanent Demon Slayer Mark & Transparent World golden-crimson halo."
        ));
    }

    private static void register(CharacterDefinition def) {
        BY_ID.put(def.id, def);
        BY_SWORD_ID.put(def.swordId, def);
    }

    public static CharacterDefinition getById(String id) {
        return id == null ? null : BY_ID.get(id);
    }

    public static CharacterDefinition getBySwordId(String swordId) {
        return swordId == null ? null : BY_SWORD_ID.get(swordId);
    }

    public static Collection<CharacterDefinition> all() {
        return Collections.unmodifiableCollection(BY_ID.values());
    }
}
