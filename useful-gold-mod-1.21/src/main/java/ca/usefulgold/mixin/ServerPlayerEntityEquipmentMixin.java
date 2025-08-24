package ca.usefulgold.mixin;

import ca.usefulgold.UsefulGoldMod;
import ca.usefulgold.items.Equipment;
import it.unimi.dsi.fastutil.Hash;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import org.apache.logging.log4j.core.jmx.Server;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.Array;
import java.util.*;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityEquipmentMixin {
    @Shadow public abstract ServerWorld getWorld();

    @Shadow @Nullable public abstract Text getPlayerListName();

    @Shadow @Final private MinecraftServer server;

    HashMap<Equipment, Boolean> equipped = new HashMap<Equipment, Boolean>();

    @Inject(at = @At("HEAD"), method = "tick")
    private void equipment_in_inventory(CallbackInfo ci){
        // get ServerPlayerEntity instance of self
        ServerPlayerEntity self = null;
        List<ServerPlayerEntity> players = this.getWorld().getPlayers();
        for (ServerPlayerEntity curr : this.getWorld().getPlayers()) {
            if (Objects.equals(curr.toString(), this.toString())) {
                self = curr;
            }
        }

        if (self != null) {
            PlayerInventory inventory = self.getInventory();

            equipped.replaceAll((e, v) -> false); // make every equipment "not equipped"

            for (int i = 0; i < inventory.size(); i++){
                ItemStack curr_item_stack = inventory.getStack(i);
                Item curr_item = curr_item_stack.getItem();
                if (curr_item instanceof Equipment){
                    equipped.put((Equipment) curr_item, true); // we found the equipment
                    if (!((Equipment) curr_item).is_buff_applied()){
                        ((Equipment) curr_item).putBuffOnPlayer(self, curr_item_stack);
                    }
                    else{
                        ((Equipment) curr_item).tickBuff();
                    }
                }
            }

            // for when an item is deleted from the inventory, such as the creative menu
            for (Equipment equipment: equipped.keySet()){
                if (!equipped.get(equipment)){
                    if (equipment.is_buff_applied()){
                        equipment.removeBuffFromPlayer(); //equipment no longer in inventory
                        equipped.remove(equipment); // no longer have to check to remove buff
                    }
                }
            }

        }
    }

}
