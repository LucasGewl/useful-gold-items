package ca.usefulgold.mixin;

import ca.usefulgold.UsefulGoldMod;
import ca.usefulgold.items.Equipment;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityEquipmentMixin {

    @Shadow public abstract PlayerInventory getInventory();

    @Inject(at = @At("HEAD"),  method="tick")
    private void tick_equipment(CallbackInfo info){
        PlayerInventory inventory = this.getInventory();
        for (int i = 0; i < inventory.size();  i++){
            ItemStack curr_item_stack = inventory.getStack(i);
            Item curr_item = curr_item_stack.getItem();
            if (curr_item instanceof Equipment){
                boolean is_buff_applied = ((Equipment) curr_item).get_buff_applied();
                if (!is_buff_applied) {
                    UsefulGoldMod.LOGGER.info("Put buff on player in mixin");
                    // todo: relearn networking, probably need to send a payload to server to add status effect, but dont for removing since the methods take different params
                    if (inventory.player.getWorld().getServer() != null){
                        UsefulGoldMod.LOGGER.info("Inventory player has a server");
                    }
                    else{
                        UsefulGoldMod.LOGGER.info("Inventory player has no server");
                    }
                    ((Equipment) curr_item).putBuffOnPlayer(inventory.player);
                }
                else{
                    ((Equipment) curr_item).tickBuff(inventory.player);
                }
            }
        }
    }


}
