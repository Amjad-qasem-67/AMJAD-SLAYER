# AMJAD DEMON SLAYER ULTIMATE — Character Database

Target environment: **Minecraft Java Edition 1.16.5**, **Fabric Loader 0.20.1** (`fabric-loader-0.20.1-1.16.5`), **Java 8 bytecode**.
Total playable characters: **22**.

> **Canon vs. Gameplay Note**: Appearance, weapons, and technique names draw from official *Demon Slayer: Kimetsu no Yaiba* lore. Damage numbers, cooldowns, energy costs, Minecraft status effects, and weapon forms for bare-handed/cloth users (Nezuko, Akaza, Daki, Muzan) are original RPG gameplay adaptations balanced for Minecraft 1.16.5 survival and multiplayer.

| # | Character | Faction | Breathing / Art | Weapon | Base Dmg | Max Energy |
|---|---|---|---|---|---:|---:|
| 1 | **Kokushibo** | DEMON | Moon Breathing | Kyokusei Flesh Blade | 12.0 | 140 |
| 2 | **Muzan Kibutsuji** | DEMON | Biokinesis & Demon Blood | Crimson Biokinesis Whip | 12.5 | 150 |
| 3 | **Tanjiro Kamado** | SLAYER | Sun & Water Breathing | Black Sun-Water Nichirin | 9.5 | 120 |
| 4 | **Nezuko Kamado** | DEMON | Blood Demon Art: Exploding Blood | Exploding Blood Claws | 8.5 | 115 |
| 5 | **Zenitsu Agatsuma** | SLAYER | Thunder Breathing | Golden Lightning Nichirin | 9.0 | 110 |
| 6 | **Inosuke Hashibira** | SLAYER | Beast Breathing | Serrated Beast Nichirin | 9.5 | 115 |
| 7 | **Kyojuro Rengoku** | SLAYER | Flame Breathing | Flame Hashira Nichirin | 11.0 | 130 |
| 8 | **Giyu Tomioka** | SLAYER | Water Breathing | Water Hashira Nichirin | 10.0 | 125 |
| 9 | **Shinobu Kocho** | SLAYER | Insect Breathing | Wisteria Stinger Nichirin | 8.0 | 120 |
| 10 | **Sanemi Shinazugawa** | SLAYER | Wind Breathing | Wind Hashira Nichirin | 11.0 | 130 |
| 11 | **Obanai Iguro** | SLAYER | Serpent Breathing | Serpent Curved Nichirin | 10.0 | 125 |
| 12 | **Mitsuri Kanroji** | SLAYER | Love Breathing | Love Whip-Blade Nichirin | 9.5 | 125 |
| 13 | **Muichiro Tokito** | SLAYER | Mist Breathing | Mist Hashira Nichirin | 10.0 | 125 |
| 14 | **Gyomei Himejima** | SLAYER | Stone Breathing | Stone Hashira Flail-Axe | 13.0 | 140 |
| 15 | **Akaza** | DEMON | Destructive Death (Soryu Martial Arts) | Destructive Death Gauntlets | 11.0 | 135 |
| 16 | **Doma** | DEMON | Cryokinesis (Blood Demon Art) | Golden War Fans | 10.5 | 135 |
| 17 | **Gyutaro** | DEMON | Blood Demon Art: Poison Blood Sickles | Flesh Blood Sickles | 10.5 | 125 |
| 18 | **Daki** | DEMON | Blood Demon Art: Obi Sash Manipulation | Crimson Obi Sash Blade | 9.5 | 120 |
| 19 | **Tengen Uzui** | SLAYER | Sound Breathing | Twin Sound Cleavers | 11.5 | 130 |
| 20 | **Genya Shinazugawa** | SLAYER | Nichirin Shotgun & Demon Absorption | Nichirin Sawed-Off & Wakizashi | 9.5 | 120 |
| 21 | **Kanao Tsuyuri** | SLAYER | Flower Breathing | Petal Flower Nichirin | 9.5 | 120 |
| 22 | **Yoriichi Tsugikuni** | SLAYER | Sun Breathing (Original) | Crimson Sun Nichirin | 14.0 | 160 |

## Kokushibo (`kokushibo`)
- **Faction**: DEMON | **Style**: Moon Breathing
- **Canon Appearance**: Six-eyed demon with long dark hair in a ponytail, Demon Slayer Mark resembling flames on forehead/neck, dark purple-and-black kimono.
- **Canon Weapon**: Organic flesh katana forged from his own blood/body, studded with multiple glowing yellow eyes along the blade and crossguard.
- **Mod Item**: `kokushibo_sword` (*Kyokusei Flesh Blade*, archetype `FLESH_KATANA`)
- **Transformation Visual**: Activates Transparent World aura and lengthens flesh blade visual effects (Six-Eye Demon Mark glow).
- **Abilities**:
  - **Z — Dark Moon, Evening Palace** (`SLASH_WAVE`, CD: 6.0s, Energy: 22, Dmg: 10.0): Wide crescent moon slash releasing sweeping purple arc.
  - **X — Pearl Flower Moongazing** (`MULTI_SLASH`, CD: 8.0s, Energy: 30, Dmg: 13.0): Rapid flurry of vertical and horizontal crescent blades.
  - **C — Loathsome Moon, Chains** (`AOE_BURST`, CD: 11.0s, Energy: 38, Dmg: 16.0): Circular ring of chaotic miniature moon blades around caster.
  - **V (Ultimate) — Moonbow, Half Moon** (`ULTIMATE_STORM`, CD: 22.0s, Energy: 75, Dmg: 26.0): Colossal barrage of sweeping crescent waves shredding all nearby foes.

## Muzan Kibutsuji (`muzan`)
- **Faction**: DEMON | **Style**: Biokinesis & Demon Blood
- **Canon Appearance**: Pale skin, sharp plum-red vertical-slit eyes, wavy black hair, formal dark suit or final-form white hair with toothed arm-whips.
- **Canon Weapon**: Shapeshifting bladed whips extending from his arms and back in combat form.
- **Mod Item**: `muzan_blade` (*Crimson Biokinesis Whip*, archetype `WHIP_BLADE`)
- **Transformation Visual**: Shifts into Combat Demon Form with crimson biokinetic aura and heightened regeneration.
- **Abilities**:
  - **Z — Blood Lash** (`SLASH_WAVE`, CD: 5.0s, Energy: 20, Dmg: 10.5): Long-range crimson whip sweep piercing targets.
  - **X — Cell Rupture** (`POISON_STRIKE`, CD: 8.0s, Energy: 28, Dmg: 12.0): Infectious demon blood strike applying Wither/Poison.
  - **C — Regenerative Core** (`HEAL_BUFF`, CD: 12.0s, Energy: 35, Dmg: 0.0): Rapid cellular regeneration restoring health and resistance.
  - **V (Ultimate) — Black Blood, Brambles** (`ULTIMATE_STORM`, CD: 24.0s, Energy: 80, Dmg: 28.0): Erupting cage of crimson flesh spikes and shockwaves.

## Tanjiro Kamado (`tanjiro`)
- **Faction**: SLAYER | **Style**: Sun & Water Breathing
- **Canon Appearance**: Burgundy-tipped black hair, forehead scar evolving into Sun Mark, hanafuda earrings, green-and-black checkered haori.
- **Canon Weapon**: Jet-black Nichirin katana with wheel-shaped dark guard; gains bright red heat-blade state during Sun Breathing.
- **Mod Item**: `tanjiro_sword` (*Black Sun-Water Nichirin*, archetype `KATANA`)
- **Transformation Visual**: Awakens Demon Slayer Mark and transitions blade aura from Water blue to Solar crimson.
- **Abilities**:
  - **Z — Water Surface Slash** (`SLASH_WAVE`, CD: 4.5s, Energy: 16, Dmg: 8.5): Focused horizontal water arc slicing enemies ahead.
  - **X — Water Wheel** (`DASH_STRIKE`, CD: 6.5s, Energy: 22, Dmg: 10.0): Acrobatic spinning leap slashing through targets.
  - **C — Hinokami Kagura: Dance** (`FLAME_ARC`, CD: 9.0s, Energy: 32, Dmg: 14.5): High-power solar flame arc igniting enemies.
  - **V (Ultimate) — Thirteenth Form: Solar Ring** (`ULTIMATE_STORM`, CD: 20.0s, Energy: 68, Dmg: 24.0): Continuous burning circle of Sun Breathing slashes.

## Nezuko Kamado (`nezuko`)
- **Faction**: DEMON | **Style**: Blood Demon Art: Exploding Blood
- **Canon Appearance**: Long black hair with orange-pink tips, pink eyes, bamboo muzzle, pink star-patterned kimono with dark haori.
- **Canon Weapon**: Uses enhanced demon claws, kicks, and pink Blood Demon Art flames (gameplay item modeled as Blood Claws).
- **Mod Item**: `nezuko_claws` (*Exploding Blood Claws*, archetype `CLAW`)
- **Transformation Visual**: Awakened Horned Demon Form with vine-like markings and fiery pink aura.
- **Abilities**:
  - **Z — Crimson Kick** (`DASH_STRIKE`, CD: 4.5s, Energy: 16, Dmg: 8.5): Explosive forward lunge kick launching foes back.
  - **X — Exploding Blood** (`FLAME_ARC`, CD: 7.0s, Energy: 24, Dmg: 11.5): Ignites pink demon flames that hurt hostile mobs.
  - **C — Demon Growth** (`HEAL_BUFF`, CD: 12.0s, Energy: 30, Dmg: 0.0): Boosts strength, speed, and rapid regeneration.
  - **V (Ultimate) — Pyrokinetic Blossom** (`ULTIMATE_STORM`, CD: 19.0s, Energy: 62, Dmg: 22.0): Burst of pink cleansing demon fire in a wide radius.

## Zenitsu Agatsuma (`zenitsu`)
- **Faction**: SLAYER | **Style**: Thunder Breathing
- **Canon Appearance**: Yellow-to-orange gradient hair, yellow-and-orange haori patterned with white triangles.
- **Canon Weapon**: Silver Nichirin blade with a golden lightning-bolt pattern running down the steel.
- **Mod Item**: `zenitsu_sword` (*Golden Lightning Nichirin*, archetype `KATANA`)
- **Transformation Visual**: Unconscious Focus State emitting crackling golden sparks and extreme dash speed.
- **Abilities**:
  - **Z — Thunderclap and Flash** (`LIGHTNING_DASH`, CD: 4.5s, Energy: 18, Dmg: 10.5): Blink-speed dash striking everything along the path.
  - **X — Sixfold Flash** (`MULTI_SLASH`, CD: 8.0s, Energy: 28, Dmg: 12.5): Chain of rapid lightning strikes around target.
  - **C — Heat Lightning** (`LIGHTNING_STRIKE`, CD: 9.5s, Energy: 30, Dmg: 14.0): Calls down a targeted thunderbolt on nearest enemy.
  - **V (Ultimate) — Flaming Thunder God** (`ULTIMATE_STORM`, CD: 21.0s, Energy: 72, Dmg: 26.0): Massive golden dragon dash unleashing lightning storms.

## Inosuke Hashibira (`inosuke`)
- **Faction**: SLAYER | **Style**: Beast Breathing
- **Canon Appearance**: Boar-head mask worn over a bare chest, fur waist-pelt, blue-tipped black hair.
- **Canon Weapon**: Dual indigo-grey Nichirin swords intentionally chipped into jagged saw-like edges with cloth-wrapped hilts.
- **Mod Item**: `inosuke_sword` (*Serrated Beast Nichirin*, archetype `SERRATED`)
- **Transformation Visual**: Wild Boar Frenzy aura with increased attack ferocity and knockback.
- **Abilities**:
  - **Z — First Fang: Pierce** (`DASH_STRIKE`, CD: 4.5s, Energy: 16, Dmg: 9.0): Fierce twin thrust forward breaking enemy guards.
  - **X — Second Fang: Slice** (`MULTI_SLASH`, CD: 6.5s, Energy: 22, Dmg: 10.5): X-shaped serrated slash cleaving foes.
  - **C — Seventh Form: Spatial Awareness** (`HEAL_BUFF`, CD: 12.0s, Energy: 26, Dmg: 0.0): Heightens senses, speed, and enemy detection glow.
  - **V (Ultimate) — Tenth Fang: Whirling Fangs** (`ULTIMATE_STORM`, CD: 18.0s, Energy: 58, Dmg: 21.0): Spinning vortex of serrated blades tossing enemies back.

## Kyojuro Rengoku (`rengoku`)
- **Faction**: SLAYER | **Style**: Flame Breathing
- **Canon Appearance**: Bright yellow hair with red tips, bold eyebrows, white haori edged in crimson flame gradients.
- **Canon Weapon**: Flame-patterned red/orange Nichirin katana with a white-and-orange flame-shaped tsuba.
- **Mod Item**: `rengoku_sword` (*Flame Hashira Nichirin*, archetype `KATANA`)
- **Transformation Visual**: Ignites full Flame Hashira spirit aura with continuous ember trails.
- **Abilities**:
  - **Z — Unknowing Fire** (`DASH_STRIKE`, CD: 5.0s, Energy: 20, Dmg: 11.0): Blazing forward charge engulfing targets in flame.
  - **X — Rising Scorching Sun** (`FLAME_ARC`, CD: 6.5s, Energy: 24, Dmg: 12.5): Rising vertical wheel of fire launching enemies upward.
  - **C — Flame Tiger** (`SLASH_WAVE`, CD: 10.0s, Energy: 34, Dmg: 15.5): Roaring tiger-shaped wave of intense fire.
  - **V (Ultimate) — Ninth Form: Rengoku** (`ULTIMATE_STORM`, CD: 22.0s, Energy: 74, Dmg: 27.0): Devastating dragon-flame meteor dash and inferno burst.

## Giyu Tomioka (`giyu`)
- **Faction**: SLAYER | **Style**: Water Breathing
- **Canon Appearance**: Spiky black hair in a low ponytail, deep blue eyes, half-crimson / half-geometric patterned haori.
- **Canon Weapon**: Deep ocean-blue Nichirin katana with hexagonal water-blue tsuba.
- **Mod Item**: `giyu_sword` (*Water Hashira Nichirin*, archetype `KATANA`)
- **Transformation Visual**: Activates serene Water Hashira calm aura and Demon Slayer Mark.
- **Abilities**:
  - **Z — Striking Tide** (`MULTI_SLASH`, CD: 5.0s, Energy: 18, Dmg: 9.5): Flowing succession of curving water slashes.
  - **X — Water Basin** (`AOE_BURST`, CD: 8.0s, Energy: 26, Dmg: 12.0): Circular water ring knocking back attackers.
  - **C — Constant Flux** (`DASH_STRIKE`, CD: 10.0s, Energy: 34, Dmg: 14.5): Dragon-like spiraling water dash with high power.
  - **V (Ultimate) — Eleventh Form: Dead Calm** (`HEAL_BUFF`, CD: 18.0s, Energy: 48, Dmg: 0.0): Extreme defensive lull granting Resistance IV and deflecting blows.

## Shinobu Kocho (`shinobu`)
- **Faction**: SLAYER | **Style**: Insect Breathing
- **Canon Appearance**: Black hair fading to purple tipped with a butterfly hairpin, white haori styled like butterfly wings.
- **Canon Weapon**: Ultra-thin stinger-tipped Nichirin blade designed for thrusting and delivering fictional wisteria poison.
- **Mod Item**: `shinobu_sword` (*Wisteria Stinger Nichirin*, archetype `STINGER`)
- **Transformation Visual**: Butterfly wing particle aura with elevated agility and jump boost.
- **Abilities**:
  - **Z — Butterfly Dance: Caprice** (`DASH_STRIKE`, CD: 4.5s, Energy: 16, Dmg: 8.0): Swift leaping stinger strike injecting poison.
  - **X — Bee Sting: True Flutter** (`POISON_STRIKE`, CD: 6.5s, Energy: 22, Dmg: 10.0): High-velocity piercing thrust with potent toxin.
  - **C — Dragonfly Dance** (`MULTI_SLASH`, CD: 8.5s, Energy: 28, Dmg: 11.5): Six rapid toxin-laced thrusts in quick succession.
  - **V (Ultimate) — Centipede Dance: Hundred-Legged** (`ULTIMATE_STORM`, CD: 19.0s, Energy: 64, Dmg: 21.0): Blinding zigzag barrage coating targets in wisteria venom.

## Sanemi Shinazugawa (`sanemi`)
- **Faction**: SLAYER | **Style**: Wind Breathing
- **Canon Appearance**: Spiky white hair, scarred face and chest, open uniform coat under a white haori.
- **Canon Weapon**: Emerald-green Nichirin katana with spiked dark-green tsuba.
- **Mod Item**: `sanemi_sword` (*Wind Hashira Nichirin*, archetype `KATANA`)
- **Transformation Visual**: Activates ferocious Wind Hashira Mark and swirling emerald gales.
- **Abilities**:
  - **Z — Dust Whirlwind Cutter** (`DASH_STRIKE`, CD: 4.5s, Energy: 18, Dmg: 10.5): Forward cyclone dash carving through enemies.
  - **X — Claws-Purifying Wind** (`SLASH_WAVE`, CD: 7.0s, Energy: 26, Dmg: 13.0): Four claw-like wind waves slicing outward.
  - **C — Gale, Sudden Gusts** (`AOE_BURST`, CD: 10.0s, Energy: 34, Dmg: 15.0): Explosive air burst hurling nearby foes away.
  - **V (Ultimate) — Idaten Typhoon** (`ULTIMATE_STORM`, CD: 21.0s, Energy: 70, Dmg: 25.0): Massive raging wind vortex decimating the battlefield.

## Obanai Iguro (`obanai`)
- **Faction**: SLAYER | **Style**: Serpent Breathing
- **Canon Appearance**: Black hair, heterochromatic eyes (yellow/turquoise), mouth bandages, black-and-white striped haori, white serpent Kaburamaru.
- **Canon Weapon**: Lavender-grey wavy kris-style Nichirin blade built for twisting strikes around defenses.
- **Mod Item**: `obanai_sword` (*Serpent Curved Nichirin*, archetype `WAVED`)
- **Transformation Visual**: Serpent Hashira Mark with twisting mist-grey sword arcs.
- **Abilities**:
  - **Z — Winding Serpent Slash** (`SLASH_WAVE`, CD: 5.0s, Energy: 18, Dmg: 9.5): Snaking curved wave bending through enemy lines.
  - **X — Venom Fangs of the Narrow Head** (`DASH_STRIKE`, CD: 7.0s, Energy: 24, Dmg: 11.5): Curving blink strike to the target's blind spot.
  - **C — Coil Choke** (`AOE_BURST`, CD: 9.5s, Energy: 30, Dmg: 13.5): Spiraling constrictor strike slowing and damaging foes.
  - **V (Ultimate) — Twin-Headed Reptile** (`ULTIMATE_STORM`, CD: 20.0s, Energy: 66, Dmg: 23.0): Dual slithering waves devastating a wide cone.

## Mitsuri Kanroji (`mitsuri`)
- **Faction**: SLAYER | **Style**: Love Breathing
- **Canon Appearance**: Three thick braids fading from pink to lime green, white haori, playful affectionate demeanor.
- **Canon Weapon**: Ultra-thin flexible whip-like pink Nichirin blade with a four-leaf-clover heart tsuba.
- **Mod Item**: `mitsuri_sword` (*Love Whip-Blade Nichirin*, archetype `WHIP_BLADE`)
- **Transformation Visual**: Heart-shaped Love Hashira Mark with glowing rose ribbon trails.
- **Abilities**:
  - **Z — Shivers of First Love** (`DASH_STRIKE`, CD: 4.5s, Energy: 18, Dmg: 9.5): Whip-like sweeping lunge across wide distance.
  - **X — Love Pangs** (`SLASH_WAVE`, CD: 7.0s, Energy: 24, Dmg: 11.5): Arcing pink ribbon slashes hitting multiple targets.
  - **C — Catlove Shower** (`MULTI_SLASH`, CD: 9.5s, Energy: 32, Dmg: 13.5): Acrobatic arched storm of rapid whip strikes.
  - **V (Ultimate) — Swaying Love, Wildclaw** (`ULTIMATE_STORM`, CD: 19.5s, Energy: 65, Dmg: 22.5): Twirling cyclone of elongated pink whip blades.

## Muichiro Tokito (`muichiro`)
- **Faction**: SLAYER | **Style**: Mist Breathing
- **Canon Appearance**: Long black hair fading to mint-cyan, pale mint eyes, baggy dark uniform obscuring movement.
- **Canon Weapon**: Pure white Nichirin katana with rectangular hollowed-out guard.
- **Mod Item**: `muichiro_sword` (*Mist Hashira Nichirin*, archetype `KATANA`)
- **Transformation Visual**: Cloud-marked Mist Hashira state with dense pale-blue shroud.
- **Abilities**:
  - **Z — Low Clouds, Distant Haze** (`DASH_STRIKE`, CD: 4.5s, Energy: 16, Dmg: 9.5): Quick straight thrust cloaked in mist.
  - **X — Eight-Layered Mist** (`MULTI_SLASH`, CD: 7.0s, Energy: 24, Dmg: 11.5): Rapid layered slashes disrupting enemy timing.
  - **C — Scattering Mist Splash** (`AOE_BURST`, CD: 9.0s, Energy: 28, Dmg: 12.5): Explosive mist cloud blinding and slowing foes.
  - **V (Ultimate) — Seventh Form: Obscuring Clouds** (`ULTIMATE_STORM`, CD: 20.0s, Energy: 66, Dmg: 23.0): Shifts speed inside thick mist for rapid invisible strikes.

## Gyomei Himejima (`gyomei`)
- **Faction**: SLAYER | **Style**: Stone Breathing
- **Canon Appearance**: Towering blind monk-slayer with forehead scar, massive prayer beads, olive-green haori.
- **Canon Weapon**: Chained spiked Nichirin flail paired with a heavy pole-axe connected by pure Nichirin chain.
- **Mod Item**: `gyomei_flail` (*Stone Hashira Flail-Axe*, archetype `FLAIL_AXE`)
- **Transformation Visual**: Cracked-stone Hashira Mark granting immense toughness and earth particles.
- **Abilities**:
  - **Z — Serpentinite Bipolar** (`SLASH_WAVE`, CD: 6.0s, Energy: 22, Dmg: 12.5): Sweeping heavy chain-axe arc crushing armor.
  - **X — Upper Smash** (`AOE_BURST`, CD: 8.5s, Energy: 30, Dmg: 15.0): Ground slam sending shockwave tremors outward.
  - **C — Stone Skin** (`HEAL_BUFF`, CD: 12.0s, Energy: 32, Dmg: 0.0): Hardens defense with Resistance III and Knockback immunity.
  - **V (Ultimate) — Arcs of Justice** (`ULTIMATE_STORM`, CD: 23.0s, Energy: 76, Dmg: 28.0): Catastrophic spinning flail-and-axe barrage shattering terrain.

## Akaza (`akaza`)
- **Faction**: DEMON | **Style**: Destructive Death (Soryu Martial Arts)
- **Canon Appearance**: Short bright pink hair, blue line tattoos across pale skin, gold eyes reading 'Upper Three', short magenta vest.
- **Canon Weapon**: Bare-handed martial artist firing compressed air shockwaves (modeled as glowing energy gauntlets).
- **Mod Item**: `akaza_gauntlets` (*Destructive Death Gauntlets*, archetype `GAUNTLET`)
- **Transformation Visual**: Glowing blue Compass Needle aura beneath the player's feet.
- **Abilities**:
  - **Z — Air Type** (`SLASH_WAVE`, CD: 4.5s, Energy: 18, Dmg: 10.5): Long-range invisible air cannon punches.
  - **X — Disorder** (`MULTI_SLASH`, CD: 7.0s, Energy: 26, Dmg: 13.0): Blistering barrage of overlapping shockwave fists.
  - **C — Compass Needle** (`HEAL_BUFF`, CD: 12.0s, Energy: 30, Dmg: 0.0): Deploys snowflake compass granting haste and strength.
  - **V (Ultimate) — Blue Silver Chaotic Afterglow** (`ULTIMATE_STORM`, CD: 21.0s, Energy: 72, Dmg: 26.0): Omni-directional storm of devastating air-pressure blows.

## Doma (`doma`)
- **Faction**: DEMON | **Style**: Cryokinesis (Blood Demon Art)
- **Canon Appearance**: Pale blond hair with blood-red stain on crown, rainbow-colored eyes, ornate crimson tunic.
- **Canon Weapon**: Twin razor-sharp golden tessen war fans used to spread lethal frost clouds.
- **Mod Item**: `doma_fans` (*Golden War Fans*, archetype `FAN`)
- **Transformation Visual**: Surrounds player with shimmering lotus frost crystals and golden accents.
- **Abilities**:
  - **Z — Lotus Vines** (`ICE_WAVE`, CD: 5.5s, Energy: 20, Dmg: 10.0): Freezing frost vines slowing and damaging targets.
  - **X — Freezing Clouds** (`AOE_BURST`, CD: 8.5s, Energy: 28, Dmg: 12.0): Chilling mist zone inflicting Slowness III and frost damage.
  - **C — Barren Hanging Garden** (`MULTI_SLASH`, CD: 10.0s, Energy: 32, Dmg: 13.5): Flurry of fan-slashed ice arcs cutting enemies.
  - **V (Ultimate) — Rime - Water Lily Bodhisattva** (`ULTIMATE_STORM`, CD: 23.0s, Energy: 76, Dmg: 26.0): Towering ice blizzard freezing all nearby enemies.

## Gyutaro (`gyutaro`)
- **Faction**: DEMON | **Style**: Blood Demon Art: Poison Blood Sickles
- **Canon Appearance**: Gaunt scarred demon with jagged black-and-green hair, dark blotches, sickly pale complexion.
- **Canon Weapon**: Twin curved sickles formed from his own flesh and venom-infused blood.
- **Mod Item**: `gyutaro_sickle` (*Flesh Blood Sickles*, archetype `SICKLE`)
- **Transformation Visual**: Toxic crimson-green mist enveloping the sickles.
- **Abilities**:
  - **Z — Flying Blood Sickles** (`POISON_STRIKE`, CD: 5.0s, Energy: 18, Dmg: 9.5): Hurls venomous crimson-green blades at targets.
  - **X — Rampant Arc Rampage** (`MULTI_SLASH`, CD: 7.5s, Energy: 26, Dmg: 12.0): Sweeping barrage of poison-coated sickle slashes.
  - **C — Blood Venom** (`HEAL_BUFF`, CD: 12.0s, Energy: 28, Dmg: 0.0): Grants toxic aura retaliating against melee attackers.
  - **V (Ultimate) — Rotating Circular Slashes** (`ULTIMATE_STORM`, CD: 20.0s, Energy: 68, Dmg: 24.0): Explosive 360-degree blood-blade maelstrom.

## Daki (`daki`)
- **Faction**: DEMON | **Style**: Blood Demon Art: Obi Sash Manipulation
- **Canon Appearance**: Oiran demon with silver-green hair, floral ornaments, and trailing silk obi sashes.
- **Canon Weapon**: Razor-edged living silk obi sashes able to slice structures from afar.
- **Mod Item**: `daki_obi` (*Crimson Obi Sash Blade*, archetype `WHIP_BLADE`)
- **Transformation Visual**: Floating glowing silk sashes encircling the character.
- **Abilities**:
  - **Z — Eight-Layered Obi Slash** (`SLASH_WAVE`, CD: 5.0s, Energy: 18, Dmg: 9.5): Wide layered silk slashes tearing forward.
  - **X — Silk Whip Snare** (`DASH_STRIKE`, CD: 7.0s, Energy: 24, Dmg: 10.5): Pulls and lashes targets with sweeping obi ribbons.
  - **C — Sash Barrier** (`HEAL_BUFF`, CD: 11.0s, Energy: 26, Dmg: 0.0): Protective silk wrap granting temporary Absorption.
  - **V (Ultimate) — Crimson Ribbon Storm** (`ULTIMATE_STORM`, CD: 19.0s, Energy: 62, Dmg: 22.0): Frenzied multi-directional obi assault.

## Tengen Uzui (`tengen`)
- **Faction**: SLAYER | **Style**: Sound Breathing
- **Canon Appearance**: Tall muscular shinobi with white hair, jeweled headband, flashy red eye markings, sleeveless uniform.
- **Canon Weapon**: Massive dual notched amber-and-dark-steel Nichirin cleavers linked by a heavy chain.
- **Mod Item**: `tengen_cleaver` (*Twin Sound Cleavers*, archetype `CLEAVER`)
- **Transformation Visual**: Sparkling golden-amber shinobi aura with explosive ring bursts.
- **Abilities**:
  - **Z — Roar** (`AOE_BURST`, CD: 5.5s, Energy: 20, Dmg: 11.0): Explosive downward cleaver slam blasting nearby foes.
  - **X — Constant Resounding Slashes** (`MULTI_SLASH`, CD: 8.0s, Energy: 28, Dmg: 13.5): Spinning chained-cleaver explosions.
  - **C — String Performance** (`DASH_STRIKE`, CD: 10.0s, Energy: 34, Dmg: 15.0): High-speed rhythmic charge through explosive beads.
  - **V (Ultimate) — Musical Score Finale** (`ULTIMATE_STORM`, CD: 22.0s, Energy: 72, Dmg: 25.0): Deafening symphony of thunderous explosive slashes.

## Genya Shinazugawa (`genya`)
- **Faction**: SLAYER | **Style**: Nichirin Shotgun & Demon Absorption
- **Canon Appearance**: Tall mohawk with scar across nose, maroon haori, aggressive demon-hybrid eyes when transformed.
- **Canon Weapon**: Double-barreled sawed-off shotgun firing Nichirin pellets paired with a short wakizashi blade.
- **Mod Item**: `genya_gunblade` (*Nichirin Sawed-Off & Wakizashi*, archetype `GUNBLADE`)
- **Transformation Visual**: Shifts eyes black with yellow irises and emits purple hybrid aura.
- **Abilities**:
  - **Z — Nichirin Buckshot** (`SLASH_WAVE`, CD: 4.5s, Energy: 18, Dmg: 10.0): Fires explosive spread blast straight ahead.
  - **X — Hybrid Slash** (`DASH_STRIKE`, CD: 6.5s, Energy: 22, Dmg: 10.5): Lunging wakizashi strike boosted by demon vigor.
  - **C — Demon Assimilation** (`HEAL_BUFF`, CD: 12.0s, Energy: 30, Dmg: 0.0): Temporarily gains demon regeneration and strength.
  - **V (Ultimate) — Bloodshot Volley** (`ULTIMATE_STORM`, CD: 19.0s, Energy: 62, Dmg: 22.0): Overcharged barrage of Nichirin shells and dark slashes.

## Kanao Tsuyuri (`kanao`)
- **Faction**: SLAYER | **Style**: Flower Breathing
- **Canon Appearance**: Side ponytail with butterfly clasp, lilac-pink eyes, crisp white cape over Demon Slayer uniform.
- **Canon Weapon**: Soft pink-tinted Nichirin katana with delicate petal-trimmed tsuba.
- **Mod Item**: `kanao_sword` (*Petal Flower Nichirin*, archetype `KATANA`)
- **Transformation Visual**: Swirling sakura petals and luminous vermilion perception aura.
- **Abilities**:
  - **Z — Honorable Shadow Plum** (`MULTI_SLASH`, CD: 5.0s, Energy: 18, Dmg: 9.5): Graceful defensive flurry deflecting attacks.
  - **X — Crimson Hanagoromo** (`SLASH_WAVE`, CD: 7.0s, Energy: 24, Dmg: 11.5): Single twisting petal-pink wave arc.
  - **C — Whirling Peach** (`DASH_STRIKE`, CD: 8.5s, Energy: 26, Dmg: 12.0): Evading leap turning into a precision strike.
  - **V (Ultimate) — Equinoctial Vermilion Eye** (`ULTIMATE_STORM`, CD: 21.0s, Energy: 66, Dmg: 24.0): Hyper-perception state slowing perceived combat with rapid petals.

## Yoriichi Tsugikuni (`yoriichi`)
- **Faction**: SLAYER | **Style**: Sun Breathing (Original)
- **Canon Appearance**: Long crimson-tipped dark hair in a ponytail, permanent flame-shaped forehead mark, red haori, hanafuda earrings.
- **Canon Weapon**: Jet-black blade that burns bright crimson-red in battle, with black-and-gold tsuba.
- **Mod Item**: `yoriichi_sword` (*Crimson Sun Nichirin*, archetype `KATANA`)
- **Transformation Visual**: Permanent Demon Slayer Mark & Transparent World golden-crimson halo.
- **Abilities**:
  - **Z — Dance of the Sun** (`FLAME_ARC`, CD: 4.5s, Energy: 20, Dmg: 12.5): Radiant solar arc slicing cleanly through armor.
  - **X — Clear Blue Sky** (`MULTI_SLASH`, CD: 7.0s, Energy: 28, Dmg: 15.0): 360-degree blazing sun wheel incinerating foes.
  - **C — Beneficent Radiance** (`DASH_STRIKE`, CD: 9.0s, Energy: 32, Dmg: 16.5): Spiraling solar leap obliterating everything in path.
  - **V (Ultimate) — Thirteenth Form: Origin Sun** (`ULTIMATE_STORM`, CD: 22.0s, Energy: 80, Dmg: 32.0): Unstoppable chain of twelve linked solar forms.
