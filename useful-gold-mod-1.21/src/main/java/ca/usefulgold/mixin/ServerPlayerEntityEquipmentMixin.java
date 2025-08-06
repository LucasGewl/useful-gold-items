package ca.usefulgold.mixin;

import ca.usefulgold.UsefulGoldMod;
import ca.usefulgold.items.Equipment;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import org.apache.logging.log4j.core.jmx.Server;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Objects;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityEquipmentMixin {
    @Shadow public abstract ServerWorld getWorld();

    @Shadow @Nullable public abstract Text getPlayerListName();

    @Shadow @Final private MinecraftServer server;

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

            for (int i = 0; i < inventory.size(); i++){
                Item curr_item = inventory.getStack(i).getItem();
                if (curr_item instanceof Equipment){
                    // UsefulGoldMod.LOGGER.info("Found equipment: {}", curr_item.toString());
                    if (!((Equipment) curr_item).is_buff_applied()){
                        ((Equipment) curr_item).putBuffOnPlayer(self);
                    }
                    else{
                        ((Equipment) curr_item).tickBuff();
                    }
                }
            }

        }
    }

}
