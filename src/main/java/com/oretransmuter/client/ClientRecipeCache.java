package com.oretransmuter.client;

import com.oretransmuter.OreTransmuter;
import com.oretransmuter.recipe.OreTransmuteRecipe;
import com.oretransmuter.registry.ModRecipes;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;

import java.util.List;

@EventBusSubscriber(modid = OreTransmuter.MOD_ID, value = Dist.CLIENT)
public class ClientRecipeCache {

    private static List<RecipeHolder<OreTransmuteRecipe>> recipes = List.of();

    @SubscribeEvent
    public static void onRecipesReceived(RecipesReceivedEvent event) {
        recipes = List.copyOf(event.getRecipeMap().byType(ModRecipes.TRANSMUTING_TYPE.get()));
    }

    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        recipes = List.of();
    }

    public static List<RecipeHolder<OreTransmuteRecipe>> getRecipes() {
        return recipes;
    }
}
