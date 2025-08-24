package ca.usefulgold.mixin;

import ca.usefulgold.MixinHelpers;
import ca.usefulgold.UsefulGoldMod;
import ca.usefulgold.items.VitalityRing;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class VitalityRingDeathProtectionMixin {
    @Inject(method = "damage" , at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isDead()Z"))
    private void vitaliy_ring_death_protection(ServerWorld world, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir){
        LivingEntity thisObject = (LivingEntity) (Object) this;

        // Works for now, but if there is some weird stuff happening from damaging a dead player, this might revive them, idk
        if (thisObject.isDead()){
            if (thisObject instanceof ServerPlayerEntity){
                PlayerInventory inventory = ((ServerPlayerEntity) thisObject).getInventory();
                for (int i = 0; i < inventory.size(); i++){
                    ItemStack curr_item_stack = inventory.getStack(i);
                    Item curr_item = curr_item_stack.getItem();

                    if (curr_item instanceof VitalityRing){
                        ((VitalityRing) curr_item).prevent_death(curr_item_stack);
//                        UsefulGoldMod.LOGGER.info("Should prevent death");
                    }
                }
            }
        }
    }
}
