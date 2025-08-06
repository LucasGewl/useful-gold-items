package ca.usefulgold.items;

import ca.usefulgold.UsefulGoldMod;
import ca.usefulgold.effects.UsefulGoldEffects;
import ca.usefulgold.effects.VitalityEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;

public class VitalityRing extends Equipment{
    // to change health given, change amplifier. hearts given = amiplifier + 1
    int max_preventions = 5;
    int remaining_death_preventions;
    StatusEffectInstance vitality_effect = new StatusEffectInstance(UsefulGoldEffects.VITALITY, -1, 0);
    public VitalityRing(Settings settings){
        super(settings);
        this.remaining_death_preventions = this.max_preventions;
    }

    public void applyBuff(PlayerEntity holder){
        if (holder == null){
            return;
        }
        UsefulGoldMod.LOGGER.info("Health was: {}", holder.getHealth());
        holder.addStatusEffect(vitality_effect);
        UsefulGoldMod.LOGGER.info("Health now: {}", holder.getHealth());
    }

    @Override
    public void tickBuff() {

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

    public void prevent_death(){
        if (this.remaining_death_preventions > 0){
            this.get_holder().setHealth(1.0f);
            this.remaining_death_preventions -= 1;
        }
    }

    public int get_remaining_death_preventions(){
        return this.remaining_death_preventions;
    }

    public void set_remaining_death_preventions(int new_value){
        this.remaining_death_preventions = new_value;
    }

    public int get_max_preventions(){
        return this.max_preventions;
    }

    public void set_max_preventions(int new_value){
        this.max_preventions = new_value;
    }


}
