package com.oretransmuter.menu;

import com.oretransmuter.block.entity.OreTransmuterBlockEntity;
import com.oretransmuter.registry.ModMenus;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;

public class OreTransmuterMenu extends AbstractContainerMenu {

    private static final int PLAYER_INV_START = 2;
    private static final int PLAYER_INV_END = PLAYER_INV_START + 27;
    private static final int HOTBAR_END = PLAYER_INV_END + 9;

    public final OreTransmuterBlockEntity blockEntity;
    private final ContainerData containerData;

    public OreTransmuterMenu(int containerId, Inventory playerInventory, OreTransmuterBlockEntity blockEntity, ContainerData containerData) {
        super(ModMenus.ORE_TRANSMUTER.get(), containerId);
        this.blockEntity = blockEntity;
        this.containerData = containerData;

        var itemHandler = blockEntity.getItemHandler();
        addSlot(new ResourceHandlerSlot(itemHandler, itemHandler::set, OreTransmuterBlockEntity.INPUT_SLOT, 56, 35));
        addSlot(new ResourceHandlerSlot(itemHandler, itemHandler::set, OreTransmuterBlockEntity.OUTPUT_SLOT, 116, 35) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });

        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);

        addDataSlots(containerData);
    }

    public OreTransmuterMenu(int containerId, Inventory playerInventory, net.minecraft.network.RegistryFriendlyByteBuf buf) {
        this(containerId, playerInventory, getBlockEntity(playerInventory, buf), new SimpleContainerData(4));
    }

    private static OreTransmuterBlockEntity getBlockEntity(Inventory playerInventory, net.minecraft.network.RegistryFriendlyByteBuf buf) {
        BlockEntity be = playerInventory.player.level().getBlockEntity(buf.readBlockPos());
        if (be instanceof OreTransmuterBlockEntity ote) {
            return ote;
        }
        throw new IllegalStateException("Menu opened for a block without an OreTransmuterBlockEntity");
    }

    public int getProgress() {
        return containerData.get(0);
    }

    public int getMaxProgress() {
        return containerData.get(1);
    }

    public int getEnergy() {
        return containerData.get(2);
    }

    public int getMaxEnergy() {
        return containerData.get(3);
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new net.minecraft.world.inventory.Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int col = 0; col < 9; col++) {
            addSlot(new net.minecraft.world.inventory.Slot(playerInventory, col, 8 + col * 18, 142));
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        var slot = slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack stackInSlot = slot.getItem();
            result = stackInSlot.copy();

            if (index < PLAYER_INV_START) {
                if (!moveItemStackTo(stackInSlot, PLAYER_INV_START, HOTBAR_END, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (!moveItemStackTo(stackInSlot, 0, 1, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (stackInSlot.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return result;
    }

    @Override
    public boolean stillValid(Player player) {
        return blockEntity.stillValid(player);
    }
}
