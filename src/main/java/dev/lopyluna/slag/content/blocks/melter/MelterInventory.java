package dev.lopyluna.slag.content.blocks.melter;

import dev.lopyluna.slag.content.blocks.DirtyInventory;
import dev.lopyluna.slag.register.AllRecipes;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import javax.annotation.Nonnull;

public class MelterInventory extends DirtyInventory<MelterBE> {
    MelterBE be;

    public MelterInventory(int slots, MelterBE be) {
        super(slots, be, 64, true);
        this.be = be;
    }

    @Override
    public boolean isItemValid(int slot, @Nonnull ItemStack stack) {
        if (slot == MelterBE.FUEL) return stack.getBurnTime(AllRecipes.MELTING.get()) > 0;
        if (stack.getBurnTime(AllRecipes.MELTING.get()) > 0 && !be.canMelt(stack)) return false;
        return super.isItemValid(slot, stack);
    }

    @Override
    public void setChanged() {
        be.sendDataImmediately();
    }

    @Override
    protected void onContentsChanged(int slot) {
        super.onContentsChanged(slot);
        be.sendDataImmediately();
    }

    @Override
    public boolean stillValid(@Nonnull Player player) {
        return Container.stillValidBlockEntity(be, player);
    }
}
