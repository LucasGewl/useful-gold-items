package ca.usefulgold.mixin;

import ca.usefulgold.UsefulGoldMod;
import ca.usefulgold.items.Equipment;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// todo: change to ServerPlayerEntity so we can update status effects on the server side player instance
@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityEquipmentMixin {

    @Inject(at = @At("HEAD"),  method="")
    private void tick_equipment(){
//        PlayerInventory inventory = this.get_inventory();
//        for (int i = 0; i < inventory.size();  i++){
//            ItemStack curr_item_stack = inventory.getStack(i);
//            Item curr_item = curr_item_stack.getItem();
//            if (curr_item instanceof Equipment){
//                boolean is_buff_applied = ((Equipment) curr_item).get_buff_applied();
//                if (!is_buff_applied) {
//                    UsefulGoldMod.LOGGER.info("Put buff on player in mixin");
//                    if (inventory.player.getWorld().getServer() != null){
//                        UsefulGoldMod.LOGGER.info("Inventory player has a server");
//                    }
//                    else{
//                        UsefulGoldMod.LOGGER.info("Inventory player has no server");
//                    }
//                    ((Equipment) curr_item).putBuffOnPlayer(inventory.player);
//                }
//                else{
//                    ((Equipment) curr_item).tickBuff(inventory.player);
//                }
//            }
//        }
    }


}
