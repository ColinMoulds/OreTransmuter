package com.oretransmuter.registry;

import com.oretransmuter.OreTransmuter;
import com.oretransmuter.block.OreTransmuterBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(OreTransmuter.MOD_ID);

    public static final DeferredBlock<OreTransmuterBlock> ORE_TRANSMUTER = BLOCKS.registerBlock(
            "ore_transmuter",
            OreTransmuterBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(3.5F, 6.0F)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> state.getValue(OreTransmuterBlock.LIT) ? 13 : 0)
    );
}
