package org.niki.hardenchantment.Event.xp;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerXpEvent;
import org.niki.hardenchantment.Config;

public class XPEventHandler {
    @SubscribeEvent
    public void onXpChange(PlayerXpEvent.XpChange event){
        if(event.getEntity().level().isClientSide()){
            return;
        }
        int originalXP = event.getAmount();

        if(originalXP <= 0){
            return;
        }

        int correction = Config.XP_CORRECTION.getAsInt();
        correction = Math.clamp(correction, 0 , 100);

        int correctedXP = (int) ((long) originalXP * correction / 100);

        event.setAmount(correctedXP);
    }
}
