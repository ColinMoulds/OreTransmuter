# Ore Transmuter

Ore Transmuter is a NeoForge mod for Minecraft 26.1.2 that adds a single machine block for converting raw ores into other ores using Forge Energy. The system is designed to feel familiar to furnace users while offering a more flexible, configurable progression mechanic.

![Ore Transmuter](img/icon.png)

> Turn ore conversion into a simple, energy-driven process that fits naturally into any tech-forward setup.

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Crafting](#crafting)
- [Requirements](#requirements)
- [Building](#building)
- [Contributing](#contributing)
- [Links](#links)
- [License](#license)

## Overview

Feed the machine an ore item and power it with FE, and it will gradually convert the input into a different ore over time. Converting to a more common ore is relatively inexpensive, while conversions to rarer materials cost significantly more energy.

The machine uses standard Forge Energy, so it can be powered by any FE-compatible system, including Mekanism, Applied Energistics 2, or other energy conduits. There is no hard dependency on a specific power mod.

## Features

- **Energy-driven ore conversion** — converts one ore into another over time using FE.
- **Configurable recipes** — conversions are data-driven through JSON recipes, making them easy to expand or rebalance.
- **Built-in recipe set** — ships with 56 default recipes covering pairwise conversions between coal, copper, iron, redstone, lapis, gold, diamond, and emerald.
- **No hard power dependency** — works with any FE-compatible power network.

## Crafting

```text
I C I
R F R
I C I
```

- `I` = Iron Ingot
- `C` = Copper Ingot
- `R` = Redstone
- `F` = Furnace

## Requirements

| Component | Version |
|---|---|
| Minecraft | 26.1.2 |
| NeoForge | 26.1.2.87 |
| Java | 25 |

## Building

Run the following from the project root:

```bash
./gradlew build
```

## Contributing

Contributions are welcome. If you want to add recipes or adjust balance, keep changes focused and make sure behavior remains easy to understand.

## Links

- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/ore-transmuter)

## License

Ore Transmuter is licensed under the project license included in this repository.
