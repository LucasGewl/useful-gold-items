package ca.usefulgold.items;

import ca.usefulgold.UsefulGoldMod;
import ca.usefulgold.components.UsefulGoldComponents;
import ca.usefulgold.components.VitalityComponent;
import ca.usefulgold.effects.UsefulGoldEffects;
import ca.usefulgold.effects.VitalityEffect;
import net.fabricmc.fabric.impl.item.ComponentTooltipAppenderRegistryImpl;
import net.minecraft.component.ComponentType;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipData;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.predicate.component.ComponentsPredicate;
import net.minecraft.text.Text;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public class VitalityRing extends Equipment{
    int max_preventions = 5;
    // todo: add a display in tooltip for remaining death preventions
    // todo: add a way to recover vitality
    public VitalityRing(Settings settings){
        super(settings);
    }

    public void applyBuff(PlayerEntity holder, ItemStack thisStack){
        if (holder == null){
            return;
        }
        UsefulGoldMod.LOGGER.info("Health was: {}", holder.getMaxHealth());
        int remaining_death_preventions = thisStack.get(UsefulGoldComponents.CURR_VITALITY_COMPONENT);
        if (remaining_death_preventions > 0){
            holder.addStatusEffect(new StatusEffectInstance(UsefulGoldEffects.VITALITY, -1, remaining_death_preventions - 1));
            ComponentTooltipAppenderRegistryImpl.addLast();
        }
        UsefulGoldMod.LOGGER.info("Health now: {}", holder.getMaxHealth());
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

    public void prevent_death(ItemStack thisStack){
        int remaining_death_preventions = thisStack.get(UsefulGoldComponents.CURR_VITALITY_COMPONENT);

        if (remaining_death_preventions > 0){
            this.get_holder().setHealth(1.0f);
//            set_remaining_death_preventions(this.get_remaining_death_preventions() - 1);
            UsefulGoldMod.LOGGER.info(String.valueOf(remaining_death_preventions));
            int new_remaining_preventions = remaining_death_preventions - 1;
            thisStack.set(UsefulGoldComponents.CURR_VITALITY_COMPONENT, new_remaining_preventions);
            // replace current vitality level with a lower one
            this.get_holder().removeStatusEffect(UsefulGoldEffects.VITALITY);
            if (new_remaining_preventions > 0){
                this.get_holder().addStatusEffect(new StatusEffectInstance(UsefulGoldEffects.VITALITY, -1, new_remaining_preventions - 1));
                UsefulGoldMod.LOGGER.info("Decremented vitality level");
            }
        }
    }

//    public int get_remaining_death_preventions(){
//        return this.remaining_death_preventions;
//    }
//
//    public void set_remaining_death_preventions(int new_value){
//        this.remaining_death_preventions = new_value;
//    }

    public int get_max_preventions(){
        return this.max_preventions;
    }

    public void set_max_preventions(int new_value){
        this.max_preventions = new_value;
    }


}
