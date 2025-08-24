package ca.usefulgold.items;

import ca.usefulgold.UsefulGoldMod;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;

import java.util.function.Consumer;

public abstract class Equipment extends Item {
    private boolean buff_applied = false;
    private PlayerEntity holder = null;

    public Equipment(Settings settings) {
        super(settings);
    }

    public boolean is_buff_applied(){
        return buff_applied;
    }

    public void set_buff_applied_value(boolean new_value){
        this.buff_applied = new_value;
    }

    public PlayerEntity get_holder() {
        return this.holder;
    }

    public void set_holder(PlayerEntity player){
        this.holder = player;
    }

    public void putBuffOnPlayer(PlayerEntity holder, ItemStack curr_item_stack){
        this.applyBuff(holder, curr_item_stack);
        this.set_holder(holder);
        this.set_buff_applied_value(true);
    }

    public void removeBuffFromPlayer(){
        UsefulGoldMod.LOGGER.info("Removed buff from {}", this.holder);
        this.removeBuff(holder);
        this.set_holder(null);
        this.set_buff_applied_value(false);
    }

    public abstract void applyBuff(PlayerEntity holder, ItemStack curr_item_stack);
    public abstract void tickBuff();
    public abstract void removeBuff(PlayerEntity holder);

}
