package ca.usefulgold.items;

import ca.usefulgold.UsefulGoldMod;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;


public class UsefulGoldItems {
    private UsefulGoldItems(){} // idk what this does but i saw it on the wiki, imma try removing it

    public static Item register(String path, Function<Item.Settings, Item> factory, Item.Settings settings) {
        final RegistryKey<Item> registryKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(UsefulGoldMod.MOD_ID, path));
        return Items.register(registryKey, factory, settings);
    }

    // .attributeModifiers(AttributeModifiersComponent.builder()
    //            .add(EntityAttributes.MAX_HEALTH, new EntityAttributeModifier(Identifier.of(UsefulGoldMod.MOD_ID, "max_health_modifier"), EquipmentConstants.VITALITY_RING_HP_AMOUNT, EntityAttributeModifier.Operation.ADD_VALUE),
    //                    AttributeModifierSlot.ANY).build())
    // Above is to add the max hp attreibute modifier to the item
    public static final Item VITALITY_RING = register("vitality_ring", VitalityRing::new, new Item.Settings().maxCount(1));

    public static void registerItems(){
        UsefulGoldMod.LOGGER.info("Registering items for {}", UsefulGoldMod.MOD_ID);
    }
}
