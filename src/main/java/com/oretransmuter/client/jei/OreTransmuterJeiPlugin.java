package com.oretransmuter.client.jei;

import com.oretransmuter.OreTransmuter;
import com.oretransmuter.client.ClientRecipeCache;
import com.oretransmuter.recipe.OreTransmuteRecipe;
import com.oretransmuter.registry.ModItems;
import com.oretransmuter.registry.ModRecipes;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.types.IRecipeHolderType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

@JeiPlugin
public class OreTransmuterJeiPlugin implements IModPlugin {

    private static final Identifier PLUGIN_ID = Identifier.fromNamespaceAndPath(OreTransmuter.MOD_ID, "jei_plugin");

    private static final Supplier<IRecipeHolderType<OreTransmuteRecipe>> RECIPE_TYPE =
            IRecipeHolderType.createDeferred(ModRecipes.TRANSMUTING_TYPE::get);

    @Override
    public Identifier getPluginUid() {
        return PLUGIN_ID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new OreTransmuteRecipeCategory(registration.getJeiHelpers().getGuiHelper(), RECIPE_TYPE.get()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(RECIPE_TYPE.get(), ClientRecipeCache.getRecipes());
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(RECIPE_TYPE.get(), ModItems.ORE_TRANSMUTER.get());
    }
}
