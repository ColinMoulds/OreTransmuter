# Ore Transmuter

A NeoForge mod for Minecraft 26.1.2 that adds a single machine block: the **Ore Transmuter**, which converts one type of raw ore into another at the cost of FE (Forge Energy).

![Ore Transmuter](img/icon.png)

## What it does

Feed the machine an ore item and power it with FE, and it slowly converts the input into a different ore, consuming energy over time like a furnace consumes fuel. Converting to a more common ore is cheap; converting to a rarer one costs sharply more energy per tier of rarity.

Runs on standard FE, so it charges from any FE-compatible power mod — Mekanism cables, Applied Energistics 2's Energy Acceptor, or anything else that speaks Forge Energy — with no hard dependency on either.

All conversions are data-driven recipes (`data/oretransmuter/recipe/*.json`), so packs and other mods can add or rebalance conversions without touching code. Ships with 56 default recipes covering all pairwise conversions between coal, copper, iron, redstone, lapis, gold, diamond, and emerald.

## Crafting

```
I C I
R F R
I C I
```

`I` = Iron Ingot, `C` = Copper Ingot, `R` = Redstone, `F` = Furnace

## Building

```
./gradlew build
```

Requires Java 25 and Minecraft 26.1.2 / NeoForge 26.1.2.87.
