package org.niki.hardenchantment.Event.Enchant;

import com.llamalad7.mixinextras.sugar.Local;
import dev.shadowsoffire.apothic_enchanting.table.ApothEnchantmentMenu;
import dev.shadowsoffire.placebo.util.EnchantmentUtils;
import net.minecraft.world.entity.player.Player;
import org.niki.hardenchantment.Config;
import org.niki.hardenchantment.HardEnchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ApothEnchantmentMenu.class)
public abstract class ApothEnchantmentMenuMixin {
    @ModifyArg(
            method = "lambda$clickMenuButton$0",
            at = @At(
                    value = "INVOKE",
                    target = "Ldev/shadowsoffire/placebo/util/EnchantmentUtils;chargeExperience(Lnet/minecraft/world/entity/player/Player;I)Z",
                    remap = false
            ),
            index = 1,
            remap = false
    )
    private int hardenEnchantmentCost(
            int originalCost,
            @Local(argsOnly = true, ordinal = 1) int level,
            @Local(argsOnly = true, ordinal = 0) Player player
            ){
        if(Config.ENABLED.getAsBoolean()){
            int currentLevel = player.experienceLevel;
            int targetLevel = Math.max(0, currentLevel - level);

            return EnchantmentUtils.getTotalExperienceForLevel(currentLevel) - EnchantmentUtils.getTotalExperienceForLevel(targetLevel);
        }
        HardEnchantment.LOGGER.info("{}",originalCost);
        return originalCost;
    }
}
