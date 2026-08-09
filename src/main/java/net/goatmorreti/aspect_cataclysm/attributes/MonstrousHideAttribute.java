package net.goatmorreti.aspect_cataclysm.attributes;

import net.goatmorreti.shadow_slave.attributes.AbstractAttribute;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

/**
 * General attribute themed after the Netherite Monstrosity - Cataclysm's own wiki calls it the
 * weakest boss in the mod, but "weakest boss" still means built like a tank: bulk health and
 * knockback resistance rather than anything flashy.
 */
public class MonstrousHideAttribute extends AbstractAttribute {
    private static final String ID = "monstrous_hide";
    private static final String NAME = "Monstrous Hide";
    private static final String DESCRIPTION = "Thick, scarred, netherite-hard skin - you shrug off hits that would stagger anyone else.";

    private static final UUID HEALTH_MOD_UUID =
            UUID.nameUUIDFromBytes("aspect_cataclysm:monstrous_hide/health".getBytes(StandardCharsets.UTF_8));
    private static final UUID KNOCKBACK_MOD_UUID =
            UUID.nameUUIDFromBytes("aspect_cataclysm:monstrous_hide/knockback".getBytes(StandardCharsets.UTF_8));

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

        applyModifier(entity.getAttribute(Attributes.MAX_HEALTH), HEALTH_MOD_UUID, "Monstrous Hide Health", 6.0);
        applyModifier(entity.getAttribute(Attributes.KNOCKBACK_RESISTANCE), KNOCKBACK_MOD_UUID, "Monstrous Hide Knockback Resistance", 0.2);
    }

    private static void applyModifier(AttributeInstance instance, UUID uuid, String name, double amount) {
        if (instance == null) return;

        AttributeModifier existing = instance.getModifier(uuid);
        if (existing != null && existing.getAmount() == amount && existing.getOperation() == AttributeModifier.Operation.ADDITION) {
            return;
        }

        if (existing != null) {
            instance.removeModifier(uuid);
        }
        instance.addPermanentModifier(new AttributeModifier(uuid, name, amount, AttributeModifier.Operation.ADDITION));
    }
}
