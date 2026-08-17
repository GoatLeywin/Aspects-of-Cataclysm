package net.goatmorreti.aspect_cataclysm.attributes;

import net.lostfromsleep.dots.attributes.AbstractAttribute;
import net.lostfromsleep.dots.helpers.BonusHelper;
import net.lostfromsleep.dots.registry.BonusRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * General attribute themed after Ignis, "the most difficult of all bosses added by Cataclysm" -
 * always grants a sliver of fire resistance, and while actually on fire (Ignis's own arena keeps
 * players burning) the flame stops being a liability and starts feeding a real attack boost
 * instead, mirroring the boss's own escalating-danger fight pattern.
 */
public class IgnisEmberAttribute extends AbstractAttribute {
    private static final String ID = "ignis_ember";
    private static final String NAME = "Ignis' Ember";
    private static final String DESCRIPTION = "Carrying a coal of the most difficult fire in the world - it stops burning you and starts burning for you.";

    private static final ResourceLocation ATTACK_MOD_UUID =
            ResourceLocation.fromNamespaceAndPath("aspect_cataclysm", "ignis_ember/attack");

    @Override
    public String getId() {
        return ID;
    }

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }

    @Override
    public void apply(LivingEntity entity) {
        if (entity.level().isClientSide) return;

        BonusHelper.addResistance(entity, BonusRegistry.FIRE_RESISTANCE, 0.3F);

        AttributeInstance attack = entity.getAttribute(Attributes.ATTACK_DAMAGE);
        if (attack == null) return;

        boolean shouldHaveModifier = entity.isOnFire();
        AttributeModifier existing = attack.getModifier(ATTACK_MOD_UUID);

        if (shouldHaveModifier && existing == null) {
            attack.addTransientModifier(new AttributeModifier(ATTACK_MOD_UUID, 2.0, AttributeModifier.Operation.ADD_VALUE));
        } else if (!shouldHaveModifier && existing != null) {
            attack.removeModifier(ATTACK_MOD_UUID);
        }
    }
}
