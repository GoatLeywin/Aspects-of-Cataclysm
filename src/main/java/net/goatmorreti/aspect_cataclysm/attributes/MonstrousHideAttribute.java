package net.goatmorreti.aspect_cataclysm.attributes;

import net.lostfromsleep.dots.attributes.AbstractAttribute;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * General attribute themed after the Netherite Monstrosity - Cataclysm's own wiki calls it the
 * weakest boss in the mod, but "weakest boss" still means built like a tank: bulk health and
 * knockback resistance rather than anything flashy.
 */
public class MonstrousHideAttribute extends AbstractAttribute {
    private static final String ID = "monstrous_hide";
    private static final String NAME = "Monstrous Hide";
    private static final String DESCRIPTION = "Thick, scarred, netherite-hard skin - you shrug off hits that would stagger anyone else.";

    private static final ResourceLocation HEALTH_MOD_UUID =
            ResourceLocation.fromNamespaceAndPath("aspect_cataclysm", "monstrous_hide/health");
    private static final ResourceLocation KNOCKBACK_MOD_UUID =
            ResourceLocation.fromNamespaceAndPath("aspect_cataclysm", "monstrous_hide/knockback");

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

        applyModifier(entity.getAttribute(Attributes.MAX_HEALTH), HEALTH_MOD_UUID, 6.0);
        applyModifier(entity.getAttribute(Attributes.KNOCKBACK_RESISTANCE), KNOCKBACK_MOD_UUID, 0.2);
    }

    private static void applyModifier(AttributeInstance instance, ResourceLocation id, double amount) {
        if (instance == null) return;

        AttributeModifier existing = instance.getModifier(id);
        if (existing != null && existing.amount() == amount && existing.operation() == AttributeModifier.Operation.ADD_VALUE) {
            return;
        }

        if (existing != null) {
            instance.removeModifier(id);
        }
        instance.addPermanentModifier(new AttributeModifier(id, amount, AttributeModifier.Operation.ADD_VALUE));
    }
}
