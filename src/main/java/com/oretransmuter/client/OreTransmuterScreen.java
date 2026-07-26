package com.oretransmuter.client;

import com.oretransmuter.OreTransmuter;
import com.oretransmuter.menu.OreTransmuterMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class OreTransmuterScreen extends AbstractContainerScreen<OreTransmuterMenu> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(OreTransmuter.MOD_ID, "textures/gui/ore_transmuter.png");

    private static final int PROGRESS_ARROW_X = 79;
    private static final int PROGRESS_ARROW_Y = 34;
    private static final int PROGRESS_ARROW_WIDTH = 24;
    private static final int PROGRESS_ARROW_HEIGHT = 17;

    private static final int ENERGY_BAR_X = 12;
    private static final int ENERGY_BAR_Y = 18;
    private static final int ENERGY_BAR_WIDTH = 8;
    private static final int ENERGY_BAR_HEIGHT = 50;

    public OreTransmuterScreen(OreTransmuterMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, 176, 166);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(graphics, mouseX, mouseY, partialTick);

        int x = this.leftPos;
        int y = this.topPos;

        graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, x, y, 0.0F, 0.0F, imageWidth, imageHeight, 256, 256);

        int progress = menu.getMaxProgress() == 0 ? 0 : (menu.getProgress() * PROGRESS_ARROW_WIDTH) / menu.getMaxProgress();
        if (progress > 0) {
            graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, x + PROGRESS_ARROW_X, y + PROGRESS_ARROW_Y,
                    176.0F, 0.0F, progress, PROGRESS_ARROW_HEIGHT, 256, 256);
        }

        int maxEnergy = menu.getMaxEnergy();
        int energyHeight = maxEnergy == 0 ? 0 : (menu.getEnergy() * ENERGY_BAR_HEIGHT) / maxEnergy;
        if (energyHeight > 0) {
            graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, x + ENERGY_BAR_X, y + ENERGY_BAR_Y + (ENERGY_BAR_HEIGHT - energyHeight),
                    176.0F, PROGRESS_ARROW_HEIGHT + (ENERGY_BAR_HEIGHT - energyHeight), ENERGY_BAR_WIDTH, energyHeight, 256, 256);
        }
    }
}
