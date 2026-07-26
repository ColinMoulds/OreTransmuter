package com.oretransmuter;

import com.oretransmuter.capability.ModCapabilities;
import com.oretransmuter.config.ModConfig;
import com.oretransmuter.registry.ModBlockEntities;
import com.oretransmuter.registry.ModBlocks;
import com.oretransmuter.registry.ModCreativeTab;
import com.oretransmuter.registry.ModItems;
import com.oretransmuter.registry.ModMenus;
import com.oretransmuter.registry.ModRecipes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig.Type;

@Mod(OreTransmuter.MOD_ID)
public class OreTransmuter {

    public static final String MOD_ID = "oretransmuter";

    public OreTransmuter(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        ModMenus.MENUS.register(modEventBus);
        ModRecipes.RECIPE_TYPES.register(modEventBus);
        ModRecipes.RECIPE_SERIALIZERS.register(modEventBus);
        ModCreativeTab.CREATIVE_TABS.register(modEventBus);

        modEventBus.addListener(ModCapabilities::register);

        modContainer.registerConfig(Type.COMMON, ModConfig.SPEC);
    }
}
