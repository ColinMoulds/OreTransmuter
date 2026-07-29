package com.oretransmuter.registry;

import com.oretransmuter.OreTransmuter;
import com.oretransmuter.item.OreTransmuterBlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OreTransmuter.MOD_ID);

    public static final DeferredItem<OreTransmuterBlockItem> ORE_TRANSMUTER = ITEMS.registerItem("ore_transmuter",
            props -> new OreTransmuterBlockItem(ModBlocks.ORE_TRANSMUTER.get(), props));
}
