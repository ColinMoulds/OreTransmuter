package com.oretransmuter.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.oretransmuter.registry.ModRecipes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategories;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleItemRecipe;

public class OreTransmuteRecipe extends SingleItemRecipe {

    public static final MapCodec<OreTransmuteRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Recipe.CommonInfo.MAP_CODEC.forGetter(recipe -> recipe.commonInfo),
            Ingredient.CODEC.fieldOf("ingredient").forGetter(SingleItemRecipe::input),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(OreTransmuteRecipe::result),
            Codec.INT.fieldOf("energy_cost").forGetter(OreTransmuteRecipe::energyCost),
            Codec.INT.fieldOf("processing_time").forGetter(OreTransmuteRecipe::processingTime)
    ).apply(instance, OreTransmuteRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, OreTransmuteRecipe> STREAM_CODEC = StreamCodec.composite(
            Recipe.CommonInfo.STREAM_CODEC, recipe -> recipe.commonInfo,
            Ingredient.CONTENTS_STREAM_CODEC, SingleItemRecipe::input,
            ItemStackTemplate.STREAM_CODEC, OreTransmuteRecipe::result,
            ByteBufCodecs.VAR_INT, OreTransmuteRecipe::energyCost,
            ByteBufCodecs.VAR_INT, OreTransmuteRecipe::processingTime,
            OreTransmuteRecipe::new
    );

    private final int energyCost;
    private final int processingTime;

    public OreTransmuteRecipe(Recipe.CommonInfo commonInfo, Ingredient ingredient, ItemStackTemplate result, int energyCost, int processingTime) {
        super(commonInfo, ingredient, result);
        this.energyCost = energyCost;
        this.processingTime = processingTime;
    }

    public int energyCost() {
        return energyCost;
    }

    public int processingTime() {
        return processingTime;
    }

    public int energyPerTick() {
        return Math.max(1, energyCost / Math.max(1, processingTime));
    }

    public ItemStack getResultItem() {
        return result().create();
    }

    @Override
    public String group() {
        return "";
    }

    @Override
    public RecipeSerializer<OreTransmuteRecipe> getSerializer() {
        return ModRecipes.TRANSMUTING_SERIALIZER.get();
    }

    @Override
    public RecipeType<OreTransmuteRecipe> getType() {
        return ModRecipes.TRANSMUTING_TYPE.get();
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.STONECUTTER;
    }
}
