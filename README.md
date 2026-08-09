# Aspects of Cataclysm

A **Dawn of the Spell** (Shadow Slave mod, `dots`) addon that weaves six new Aspects out of
[The Cataclysm](https://www.curseforge.com/minecraft/mc-mods/the-cataclysm)'s bosses and gear.

**Status: 0.1.0-alpha — first alpha release.** Expect balance passes and possible breaking changes
before a stable release.

## Requirements

- Minecraft 1.20.1, Forge 47.3.0+
- Dawn of the Spell (`dots`) `0.2.0-alpha` or newer
- [The Cataclysm](https://www.curseforge.com/minecraft/mc-mods/the-cataclysm)
- [Curios API](https://www.curseforge.com/minecraft/mc-mods/curios)
- [GeckoLib](https://www.curseforge.com/minecraft/mc-mods/geckolib)

## What it adds

Six new Aspects, each with its own Flaws, Innate Abilities, and Aspect Ability kit built around a
Cataclysm boss or creature line:

- **Phantom Prisoner** — bound to the Maledictus, with soul-form and phantom-blade abilities.
- **Drowned Herald** — bound to the Cataclysm's depths, calling Deepling allies to fight alongside you.
- **Ignis** — fire-and-ember themed, tied to the Ignis boss line.
- **Ender Guardian** — a new Void Element built around the Ender Guardian's warding/instability theme.
- **Netherite Monstrosity** — a new Monstrosity Element; Cataclysm's own "weakest boss," played as a
  lumbering, resilient entry-level Aspect.
- **Ancient Remnant** — a new Remnant Element built around endurance and sun-worn resilience.

Also registers new enchantments, attributes, and vulnerability/resistance bonuses tuned against
Cataclysm's own damage types, and wires Cataclysm's Ignitium/Cursium/Bone Reptile armor lines into
Dawn of the Spell's Memory system so rolling any piece represents the full set.

## Install order

Load after Dawn of the Spell and The Cataclysm — this addon registers into both via Dawn of the
Spell's `AddonRegistrationEvent`, which fires after both mods' own setup completes.
