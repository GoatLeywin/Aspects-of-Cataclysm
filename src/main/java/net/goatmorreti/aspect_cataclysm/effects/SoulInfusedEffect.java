package net.goatmorreti.aspect_cataclysm.effects;

import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class SoulInfusedEffect extends MobEffect {
    public SoulInfusedEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x66ccff); // Light blue color
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        BonusHelper.addPlayerDamageBonus(entity, BonusRegistry.SOUL_BONUS, ((float) (amplifier + 1) / 10));
    }
}
