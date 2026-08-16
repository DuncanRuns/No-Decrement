package me.duncanruns.nodecrement.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.inventory.Inventory;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContext;
import org.spongepowered.asm.mixin.Mixin;

import static me.duncanruns.nodecrement.Helper.enterDefinitelyDecrementArea;
import static me.duncanruns.nodecrement.Helper.exitDefinitelyDecrementArea;

@Mixin(LootTable.class)
public abstract class LootTableMixin {
    @WrapMethod(method = "supplyInventory")
    private void a(Inventory inventory, LootContext context, Operation<Void> original) {
        try {
            enterDefinitelyDecrementArea();
            original.call(inventory, context);
        } finally {
            exitDefinitelyDecrementArea();
        }
    }
}
