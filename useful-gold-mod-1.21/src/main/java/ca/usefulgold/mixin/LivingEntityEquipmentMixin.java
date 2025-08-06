package ca.usefulgold.mixin;

import ca.usefulgold.items.Equipment;
import ca.usefulgold.UsefulGoldMod;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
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
            if (((Equipment) item).get_holder() instanceof ServerPlayerEntity){
                ((Equipment) item).removeBuffFromPlayer();
            }
        }
    }
}
