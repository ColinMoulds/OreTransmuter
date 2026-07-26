package com.oretransmuter.registry;

import com.oretransmuter.OreTransmuter;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OreTransmuter.MOD_ID);

    public static final DeferredItem<BlockItem> ORE_TRANSMUTER = ITEMS.registerSimpleBlockItem("ore_transmuter", ModBlocks.ORE_TRANSMUTER);
}
