package com.oretransmuter.registry;

import com.oretransmuter.OreTransmuter;
import com.oretransmuter.block.entity.OreTransmuterBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Set;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, OreTransmuter.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OreTransmuterBlockEntity>> ORE_TRANSMUTER =
            BLOCK_ENTITIES.register("ore_transmuter", () -> new BlockEntityType<>(
                    OreTransmuterBlockEntity::new,
                    Set.of(ModBlocks.ORE_TRANSMUTER.get())
            ));
}
