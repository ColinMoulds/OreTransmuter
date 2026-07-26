package com.oretransmuter.registry;

import com.oretransmuter.OreTransmuter;
import com.oretransmuter.recipe.OreTransmuteRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {

    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, OreTransmuter.MOD_ID);

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, OreTransmuter.MOD_ID);

    public static final DeferredHolder<RecipeType<?>, RecipeType<OreTransmuteRecipe>> TRANSMUTING_TYPE =
            RECIPE_TYPES.register("transmuting", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return OreTransmuter.MOD_ID + ":transmuting";
                }
            });

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<OreTransmuteRecipe>> TRANSMUTING_SERIALIZER =
            RECIPE_SERIALIZERS.register("transmuting",
                    () -> new RecipeSerializer<>(OreTransmuteRecipe.MAP_CODEC, OreTransmuteRecipe.STREAM_CODEC));
}
