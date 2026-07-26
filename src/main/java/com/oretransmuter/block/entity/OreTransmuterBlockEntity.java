package com.oretransmuter.block.entity;

import com.oretransmuter.block.OreTransmuterBlock;
import com.oretransmuter.config.ModConfig;
import com.oretransmuter.menu.OreTransmuterMenu;
import com.oretransmuter.recipe.OreTransmuteRecipe;
import com.oretransmuter.registry.ModBlockEntities;
import com.oretransmuter.registry.ModRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

import java.util.Optional;

public class OreTransmuterBlockEntity extends BaseContainerBlockEntity {

    public static final int INPUT_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;
    private static final int SLOT_COUNT = 2;

    private final class MachineItemHandler extends ItemStacksResourceHandler {
        private MachineItemHandler(int size) {
            super(size);
        }

        @Override
        protected void onContentsChanged(int index, ItemStack previousContents) {
            setChanged();
        }

        @Override
        public boolean isValid(int index, ItemResource resource) {
            return index == INPUT_SLOT;
        }

        NonNullList<ItemStack> items() {
            return this.stacks;
        }

        void setItemsList(NonNullList<ItemStack> newItems) {
            this.setStacks(newItems);
        }
    }

    private final class MachineEnergyStorage extends SimpleEnergyHandler {
        private MachineEnergyStorage(int capacity, int maxReceive) {
            super(capacity, maxReceive, 0);
        }

        @Override
        protected void onEnergyChanged(int previousAmount) {
            setChanged();
        }
    }

    private final MachineItemHandler itemHandler = new MachineItemHandler(SLOT_COUNT);
    private final MachineEnergyStorage energyHandler = new MachineEnergyStorage(
            ModConfig.MACHINE_ENERGY_CAPACITY.get(),
            ModConfig.MACHINE_MAX_RECEIVE.get());

    private final RecipeManager.CachedCheck<SingleRecipeInput, OreTransmuteRecipe> quickCheck =
            RecipeManager.createCheck(ModRecipes.TRANSMUTING_TYPE.get());

    private int progress = 0;
    private int maxProgress = 100;

    private final ContainerData containerData = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> progress;
                case 1 -> maxProgress;
                case 2 -> energyHandler.getAmountAsInt();
                case 3 -> energyHandler.getCapacityAsInt();
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> progress = value;
                case 1 -> maxProgress = value;
                default -> {
                }
            }
        }

        @Override
        public int getCount() {
            return 4;
        }
    };

    public OreTransmuterBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.ORE_TRANSMUTER.get(), pos, blockState);
    }

    public ItemStacksResourceHandler getItemHandler() {
        return itemHandler;
    }

    public EnergyHandler getEnergyHandler() {
        return energyHandler;
    }

    public ContainerData getContainerData() {
        return containerData;
    }

    public static void serverTick(ServerLevel level, BlockPos pos, BlockState state, OreTransmuterBlockEntity blockEntity) {
        SingleRecipeInput input = new SingleRecipeInput(blockEntity.itemHandler.getResource(INPUT_SLOT).toStack(blockEntity.itemHandler.getAmountAsInt(INPUT_SLOT)));
        Optional<RecipeHolder<OreTransmuteRecipe>> recipe = input.item().isEmpty()
                ? Optional.empty()
                : blockEntity.quickCheck.getRecipeFor(input, level);

        if (recipe.isPresent() && blockEntity.canProcess(recipe.get(), input)) {
            OreTransmuteRecipe value = recipe.get().value();
            int energyPerTick = Math.max(1, (int) (value.energyPerTick() * ModConfig.ENERGY_COST_MULTIPLIER.get()));

            if (blockEntity.energyHandler.getAmountAsInt() >= energyPerTick) {
                try (Transaction transaction = Transaction.openRoot()) {
                    blockEntity.energyHandler.extract(energyPerTick, transaction);
                    transaction.commit();
                }

                blockEntity.progress++;
                blockEntity.maxProgress = value.processingTime();
                blockEntity.setChanged();

                if (blockEntity.progress >= blockEntity.maxProgress) {
                    blockEntity.craftItem(value, input);
                    blockEntity.progress = 0;
                }
            }
        } else if (blockEntity.progress > 0) {
            blockEntity.progress = 0;
            blockEntity.setChanged();
        }

        BlockState litState = state.setValue(OreTransmuterBlock.LIT, blockEntity.progress > 0);
        if (litState != state) {
            level.setBlock(pos, litState, 3);
        }
    }

    private boolean canProcess(RecipeHolder<OreTransmuteRecipe> recipeHolder, SingleRecipeInput input) {
        ItemStack result = recipeHolder.value().assemble(input);
        ItemResource outputResource = itemHandler.getResource(OUTPUT_SLOT);

        if (outputResource.isEmpty()) {
            return true;
        }
        if (!outputResource.matches(result)) {
            return false;
        }
        int currentAmount = itemHandler.getAmountAsInt(OUTPUT_SLOT);
        return currentAmount + result.getCount() <= itemHandler.getCapacityAsInt(OUTPUT_SLOT, outputResource);
    }

    private void craftItem(OreTransmuteRecipe recipe, SingleRecipeInput input) {
        ItemStack result = recipe.assemble(input);

        try (Transaction transaction = Transaction.openRoot()) {
            itemHandler.extract(INPUT_SLOT, ItemResource.of(input.item()), 1, transaction);
            transaction.commit();
        }

        ItemResource outputResource = itemHandler.getResource(OUTPUT_SLOT);
        int currentAmount = itemHandler.getAmountAsInt(OUTPUT_SLOT);
        if (outputResource.isEmpty()) {
            itemHandler.set(OUTPUT_SLOT, ItemResource.of(result), result.getCount());
        } else {
            itemHandler.set(OUTPUT_SLOT, outputResource, currentAmount + result.getCount());
        }
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("block.oretransmuter.ore_transmuter");
    }

    @Override
    protected AbstractContainerMenu createMenu(int containerId, Inventory playerInventory) {
        return new OreTransmuterMenu(containerId, playerInventory, this, containerData);
    }

    @Override
    public int getContainerSize() {
        return SLOT_COUNT;
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return itemHandler.items();
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        itemHandler.setItemsList(items);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, getItems());
        output.putInt("progress", progress);
        output.putInt("max_progress", maxProgress);
        energyHandler.serialize(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        NonNullList<ItemStack> items = NonNullList.withSize(getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, items);
        setItems(items);
        progress = input.getIntOr("progress", 0);
        maxProgress = input.getIntOr("max_progress", 100);
        energyHandler.deserialize(input);
    }
}
