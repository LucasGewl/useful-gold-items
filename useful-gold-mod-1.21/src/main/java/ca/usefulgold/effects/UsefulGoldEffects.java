package ca.usefulgold.effects;

import ca.usefulgold.UsefulGoldMod;
import ca.usefulgold.items.UsefulGoldItems;
import ca.usefulgold.items.VitalityRing;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class UsefulGoldEffects {


    public static final RegistryEntry<StatusEffect> VITALITY = registerStatusEffect("vitality",
            new VitalityEffect(StatusEffectCategory.BENEFICIAL, 0xC6B21D).addAttributeModifier(
                    EntityAttributes.MAX_HEALTH, Identifier.of(UsefulGoldMod.MOD_ID, "vitality"), 2,
                    EntityAttributeModifier.Operation.ADD_VALUE));

    private static RegistryEntry<StatusEffect> registerStatusEffect(String name, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(UsefulGoldMod.MOD_ID, name), statusEffect);
    }

    public static void registerEffects() {
        UsefulGoldMod.LOGGER.info("Registering Mod Effects for " + UsefulGoldMod.MOD_ID);
    }
}
