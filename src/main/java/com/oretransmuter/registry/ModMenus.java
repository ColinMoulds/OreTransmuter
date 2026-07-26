package com.oretransmuter.registry;

import com.oretransmuter.OreTransmuter;
import com.oretransmuter.menu.OreTransmuterMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModMenus {

    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(BuiltInRegistries.MENU, OreTransmuter.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<OreTransmuterMenu>> ORE_TRANSMUTER =
            MENUS.register("ore_transmuter", () -> IMenuTypeExtension.create(OreTransmuterMenu::new));
}
