package net.goatmorreti.aspect_cataclysm.effects;

import net.lostfromsleep.dots.helpers.BonusHelper;
import net.lostfromsleep.dots.registry.BonusRegistry;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class SoulInfusedEffect extends MobEffect {
    public SoulInfusedEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x66ccff); // Light blue color
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        BonusHelper.addPlayerDamageBonus(entity, BonusRegistry.SOUL_BONUS, ((float) (amplifier + 1) / 10));
        return true;
    }
}
