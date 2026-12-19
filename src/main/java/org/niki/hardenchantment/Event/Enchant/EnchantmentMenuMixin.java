package org.niki.hardenchantment.Event.Enchant;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.inventory.EnchantmentMenu;
import org.niki.hardenchantment.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(EnchantmentMenu.class)
public abstract class EnchantmentMenuMixin {
    @ModifyArg(
            method = "lambda$clickMenuButton$1",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;onEnchantmentPerformed(Lnet/minecraft/world/item/ItemStack;I)V"
            ),
            index = 1,
            remap = false
    )
    private int hardenchantment$modifyEnchantmentCost(
            int originalCost,
            @Local(argsOnly = true, ordinal = 0) int id
    ){
        if(!Config.ENABLED.getAsBoolean()){
            return originalCost;
        }

        EnchantmentMenu menu = (EnchantmentMenu) (Object) this;

        return menu.costs[id];
    }
}
