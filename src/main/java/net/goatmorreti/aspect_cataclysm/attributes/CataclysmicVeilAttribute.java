package net.goatmorreti.aspect_cataclysm.attributes;

import net.goatmorreti.shadow_slave.attributes.AbstractAttribute;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.LivingEntity;

/**
 * General attribute: leans on the CORRUPTION_RESISTANCE bucket AspectCataclysmRegistry#registerBonuses
 * already widened to cover Cataclysm's own boss damage types (ABYSSAL_BURN, FLAME_STRIKE, DEATHLASER,
 * LASER) - without that widening this resistance would only ever matter against nothing, since the
 * base game never deals damage through those types.
 */
public class CataclysmicVeilAttribute extends AbstractAttribute {
    private static final String ID = "cataclysmic_veil";
    private static final String NAME = "Cataclysmic Veil";
    private static final String DESCRIPTION = "You've stood in front of things that shouldn't exist and walked away - their magic doesn't bite as deep anymore.";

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

        BonusHelper.addResistance(entity, BonusRegistry.CORRUPTION_RESISTANCE, 0.35F);
    }
}
