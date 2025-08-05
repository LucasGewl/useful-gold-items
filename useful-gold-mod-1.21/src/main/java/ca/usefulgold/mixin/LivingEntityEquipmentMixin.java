package ca.usefulgold.mixin;

import ca.usefulgold.items.Equipment;
import ca.usefulgold.UsefulGoldMod;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityEquipmentMixin {
    @Inject(at = @At("HEAD"), method = "dropItem")
    private void drop_equipment(ItemStack stack, boolean dropAtSelf, boolean retainOwnership, CallbackInfoReturnable<ItemEntity> cir){
        Item item = stack.getItem();
        UsefulGoldMod.LOGGER.info(stack.toString());
        if(item instanceof Equipment){
            UsefulGoldMod.LOGGER.info("Removed buff from player in mixin");
            if (((Equipment) item).get_holder().getWorld() instanceof ServerWorld){
                UsefulGoldMod.LOGGER.info("Drop from Inventory is server side");
            }
            else{
                UsefulGoldMod.LOGGER.info("Drop from Inventory is client side");
            }

            ((Equipment) item).removeBuffFromPlayer();
        }
    }
//
//    @Inject(at = @At("TAIL"), method = "sendPickup")
//    private void pickup_equipment(Entity item, int count, CallbackInfo ci){
//        UsefulGoldMod.LOGGER.info("Picked up: {}", item);
//
//    }

}
