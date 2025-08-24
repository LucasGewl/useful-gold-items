package ca.usefulgold.components;

import ca.usefulgold.UsefulGoldMod;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.item.v1.ComponentTooltipAppenderRegistry;
import net.fabricmc.fabric.impl.item.ComponentTooltipAppenderRegistryImpl;
import net.minecraft.component.ComponentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class UsefulGoldComponents {

    public static final ComponentType<Integer> CURR_VITALITY_COMPONENT = Registry.register(
            Registries.DATA_COMPONENT_TYPE,
            Identifier.of(UsefulGoldMod.MOD_ID, "curr_vitality_component"),
            ComponentType.<Integer>builder().codec(Codec.INT).build()
    );

    public static void registerComponents(){
        UsefulGoldMod.LOGGER.info("Registering components");
    }
}
