package com.oretransmuter.capability;

import com.oretransmuter.registry.ModBlockEntities;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public class ModCapabilities {

    public static void register(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.Energy.BLOCK,
                ModBlockEntities.ORE_TRANSMUTER.get(),
                (blockEntity, side) -> blockEntity.getEnergyHandler()
        );

        event.registerBlockEntity(
                Capabilities.Item.BLOCK,
                ModBlockEntities.ORE_TRANSMUTER.get(),
                (blockEntity, side) -> blockEntity.getItemHandler()
        );
    }
}
