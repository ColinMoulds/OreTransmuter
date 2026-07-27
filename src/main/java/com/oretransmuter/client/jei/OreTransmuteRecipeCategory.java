package com.oretransmuter.client.jei;

import com.oretransmuter.recipe.OreTransmuteRecipe;
import com.oretransmuter.registry.ModItems;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeHolderType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

public class OreTransmuteRecipeCategory implements IRecipeCategory<RecipeHolder<OreTransmuteRecipe>> {

    public static final int WIDTH = 110;
    public static final int HEIGHT = 36;

    private final IRecipeHolderType<OreTransmuteRecipe> recipeType;
    private final IDrawable icon;
    private final IDrawable background;
    private final IDrawableAnimated arrow;

    public OreTransmuteRecipeCategory(IGuiHelper guiHelper, IRecipeHolderType<OreTransmuteRecipe> recipeType) {
        this.recipeType = recipeType;
        this.icon = guiHelper.createDrawableItemLike(ModItems.ORE_TRANSMUTER.get());
        this.background = guiHelper.createBlankDrawable(WIDTH, HEIGHT);
        this.arrow = guiHelper.createAnimatedRecipeArrow(80);
    }

    @Override
    public IRecipeHolderType<OreTransmuteRecipe> getRecipeType() {
        return recipeType;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("category.oretransmuter.transmuting");
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<OreTransmuteRecipe> recipeHolder, IFocusGroup focuses) {
        OreTransmuteRecipe recipe = recipeHolder.value();
        ItemStack result = recipe.getResultItem();

        builder.addSlot(RecipeIngredientRole.INPUT, 5, 10)
                .setStandardSlotBackground()
                .add(recipe.input());

        builder.addSlot(RecipeIngredientRole.OUTPUT, 89, 10)
                .setStandardSlotBackground()
                .add(result);
    }

    @Override
    public void draw(RecipeHolder<OreTransmuteRecipe> recipeHolder, IRecipeSlotsView recipeSlotsView, GuiGraphicsExtractor graphics, double mouseX, double mouseY) {
        arrow.draw(graphics, 40, 9);

        OreTransmuteRecipe recipe = recipeHolder.value();
        Component energyText = Component.translatable("category.oretransmuter.energy_cost", recipe.energyCost());
        graphics.centeredText(Minecraft.getInstance().font, energyText, WIDTH / 2, HEIGHT - 9, 0x404040);
    }
}
