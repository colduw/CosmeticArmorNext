package lain.mods.cos.impl.inventory;

import lain.mods.cos.api.inventory.CAStacksBase;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;

public class InventoryCosArmor extends CAStacksBase implements Container, MenuProvider {

    protected static final Component Name = Component.literal("InventoryCosArmor");
    protected static final int MINSIZE = 11;

    protected final Collection<Object> listeners = new CopyOnWriteArrayList<>();

    public InventoryCosArmor() {
        super(MINSIZE);
    }

    @Override
    public void clearContent() {
        for (int i = 0; i < getContainerSize(); i++) {
            setItem(i, ItemStack.EMPTY);
        }
    }

    @Override
    public AbstractContainerMenu createMenu(int windowId, Inventory invPlayer, Player player) {
        return new ContainerCosArmor(invPlayer, this, player, windowId);
    }

    @Override
    public ItemStack removeItem(int slot, int num) {
        ItemStack stack = getItem(slot);

        if (stack.isEmpty()) {
            return ItemStack.EMPTY;
        }

        ItemStack copy = stack.copy();
        ItemStack splitStack = stack.split(num);

        if (!splitStack.isEmpty()) {
            onContentsChanged(slot, copy);
        }

        return splitStack;
    }

    @Override
    public Component getDisplayName() {
        return Name;
    }

    @Override
    public int getMaxStackSize() {
        return 64;
    }

    @Override
    public int getContainerSize() {
        return stacks.size();
    }

//    @Override
//    public ItemStack getStackInSlot(int slot) {
//        return super.getStackInSlot(slot);
//    }

    @Override
    public boolean isEmpty() {
        for (int i = 0; i < getContainerSize(); i++) {
            if (!getItem(i).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack getItem(int i) {
        return stacks.get(i);
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public void setChanged() {
    }

    @Override
    protected void onContentsChanged(int slot, ItemStack pItemStack) {
        listeners.stream().filter(ContentsChangeListener.class::isInstance).map(ContentsChangeListener.class::cast).forEach(l -> l.accept(this, slot));
    }

    @Override
    protected void onLoad() {
        for (int i = 0; i < stacks.size(); i++) {
            int slot = i;
            listeners.stream().filter(ContentsChangeListener.class::isInstance).map(ContentsChangeListener.class::cast).forEach(l -> l.accept(this, slot));
        }
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return removeItem(slot, Integer.MAX_VALUE);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        onContentsChanged(slot, stacks.set(slot, stack));
    }

    @Override
    public void setSize(int size) {
        if (size < MINSIZE) {
            size = MINSIZE;
        }

        super.setSize(size);
    }

    public void setUpdateListener(ContentsChangeListener listener) {
        if (listener == null || listeners.contains(listener)) {
            return;
        }
        listeners.add(listener);
    }

    @FunctionalInterface
    public interface ContentsChangeListener {
        void accept(InventoryCosArmor inv, int slot);
    }
}
