package com.oretransmuter.registry;

import com.oretransmuter.OreTransmuter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(BuiltInRegistries.CREATIVE_MODE_TAB, OreTransmuter.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ORE_TRANSMUTER_TAB = CREATIVE_TABS.register(
            "ore_transmuter_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.oretransmuter"))
                    .icon(() -> new ItemStack(ModItems.ORE_TRANSMUTER.get()))
                    .displayItems((parameters, output) -> output.accept(ModItems.ORE_TRANSMUTER.get()))
                    .build()
    );
}
