package ca.usefulgold.items;

import ca.usefulgold.UsefulGoldMod;
import ca.usefulgold.effects.UsefulGoldEffects;
import ca.usefulgold.effects.VitalityEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;

public class VitalityRing extends Equipment{
    // to change health given, change amplifier. hearts given = amiplifier + 1
    StatusEffectInstance vitality_effect = new StatusEffectInstance(UsefulGoldEffects.VITALITY, -1, 0);
    public VitalityRing(Settings settings){
        super(settings);
    }

    public void applyBuff(PlayerEntity holder){
        if (holder == null){
            return;
        }
        UsefulGoldMod.LOGGER.info("Health was: {}", holder.getHealth());
        holder.addStatusEffect(vitality_effect);
        if (holder.getWorld().isClient){
            UsefulGoldMod.LOGGER.info("Holder in client world");
        }
        else{
            UsefulGoldMod.LOGGER.info("Holder in a server world");
        }
        if (holder.getWorld().getServer() != null){
            UsefulGoldMod.LOGGER.info("Holder has a server");
        }
        else{
            UsefulGoldMod.LOGGER.info("Holder has no server");
        }
        UsefulGoldMod.LOGGER.info("Health now: {}", holder.getHealth());
    }

    @Override
    public void tickBuff(PlayerEntity holder) {

    }

    @Override
    public void removeBuff(PlayerEntity holder) {
        UsefulGoldMod.LOGGER.info("Dropped item, vitality buff removed");
        if (holder == null){
            return;
        }
        UsefulGoldMod.LOGGER.info("Health was: {}", holder.getHealth());
        holder.removeStatusEffect(UsefulGoldEffects.VITALITY);
        UsefulGoldMod.LOGGER.info("Health now: {}", holder.getHealth());

    }
}
