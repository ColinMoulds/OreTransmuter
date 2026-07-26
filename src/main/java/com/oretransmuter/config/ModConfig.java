package com.oretransmuter.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class ModConfig {

    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue MACHINE_ENERGY_CAPACITY = BUILDER
            .comment("Internal FE buffer of the Ore Transmuter block.")
            .defineInRange("machine_energy_capacity", 10_000, 1_000, 1_000_000);

    public static final ModConfigSpec.IntValue MACHINE_MAX_RECEIVE = BUILDER
            .comment("Maximum FE/tick the Ore Transmuter can accept from adjacent cables/conduits.")
            .defineInRange("machine_max_receive", 200, 1, 100_000);

    public static final ModConfigSpec.DoubleValue ENERGY_COST_MULTIPLIER = BUILDER
            .comment("Global multiplier applied to every transmuting recipe's energy cost. 1.0 = as defined in the recipe JSON.")
            .defineInRange("energy_cost_multiplier", 1.0, 0.1, 10.0);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
