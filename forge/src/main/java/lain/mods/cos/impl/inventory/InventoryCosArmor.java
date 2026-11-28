package lain.mods.cos.impl.inventory;

import lain.mods.cos.api.inventory.CAStacksBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;

import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;

public class InventoryCosArmor extends CAStacksBase implements IInventory {
    protected static final ITextComponent Name = new TextComponentString("InventoryCosArmor");
    protected static final int MINSIZE = 11;

    protected final Collection<Object> listeners = new CopyOnWriteArrayList<>();

    public InventoryCosArmor() {
        super(MINSIZE);
    }

    @Override
    public void clear() {
        for (int i = 0; i < getSlots(); i++)
            setStackInSlot(i, ItemStack.EMPTY);
    }

    @Override
    public String getName() {
        return Name.getUnformattedComponentText();
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }

    @Override
    public ITextComponent getDisplayName() {
        return Name;
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public void markDirty() {

    }

    @Override
    public boolean isUsableByPlayer(EntityPlayer player) {
        return true;
    }

    @Override
    public void openInventory(EntityPlayer player) {

    }

    @Override
    public void closeInventory(EntityPlayer player) {

    }

    @Override
    public boolean isItemValidForSlot(int index, ItemStack stack) {
        return true;
    }

    @Override
    public int getField(int id) {
        return 0;
    }

    @Override
    public void setField(int id, int value) {

    }

    @Override
    public int getFieldCount() {
        return 0;
    }

    public int getContainerSize() {
        return getSlots();
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return super.getStackInSlot(slot);
    }

    @Override
    public ItemStack decrStackSize(int index, int count) {
        return extractItem(index, count, false);
    }

    @Override
    public ItemStack removeStackFromSlot(int index) {
        return extractItem(index, Integer.MAX_VALUE, false);
    }

    @Override
    public void setInventorySlotContents(int index, ItemStack stack) {
        setStackInSlot(index, stack);
    }

    @Override
    public int getSizeInventory() {
        return getSlots();
    }

    @Override
    public boolean isEmpty() {
        for (int i = 0; i < getSlots(); i++)
            if (!getStackInSlot(i).isEmpty())
                return false;
        return true;
    }

    @Override
    protected void onContentsChanged(int slot) {
        listeners.stream().filter(ContentsChangeListener.class::isInstance).map(ContentsChangeListener.class::cast).forEach(l -> l.accept(this, slot));
    }

    @Override
    protected void onLoad() {
        for (int i = 0; i < stacks.size(); i++) {
            int slot = i;
            listeners.stream().filter(ContentsChangeListener.class::isInstance).map(ContentsChangeListener.class::cast).forEach(l -> l.accept(this, slot));
        }
        for (String modid : hidden.keySet()) {
            for (String identifier : hidden.get(modid)) {
                listeners.stream().filter(HiddenFlagsChangeListener.class::isInstance).map(HiddenFlagsChangeListener.class::cast).forEach(l -> l.accept(this, modid, identifier));
            }
        }
    }

    @Override
    public boolean setHidden(String modid, String identifier, boolean set) {
        boolean changed = super.setHidden(modid, identifier, set);
        if (changed)
            listeners.stream().filter(HiddenFlagsChangeListener.class::isInstance).map(HiddenFlagsChangeListener.class::cast).forEach(l -> l.accept(this, modid, identifier));
        return changed;
    }

    @Override
    public void setSize(int size) {
        if (size < MINSIZE)
            size = MINSIZE;
        super.setSize(size);
    }

    public void setUpdateListener(ContentsChangeListener listener) {
        if (listener == null || listeners.contains(listener))
            return;
        listeners.add(listener);
    }

    public void setUpdateListener(HiddenFlagsChangeListener listener) {
        if (listener == null || listeners.contains(listener))
            return;
        listeners.add(listener);
    }

    @FunctionalInterface
    public interface ContentsChangeListener {

        void accept(InventoryCosArmor inv, int slot);

    }

    @FunctionalInterface
    public interface HiddenFlagsChangeListener {

        void accept(InventoryCosArmor inv, String modid, String identifier);

    }

}
