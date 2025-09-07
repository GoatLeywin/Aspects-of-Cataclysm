package net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.aspect_abilities;

import net.goatmorreti.aspect_cataclysm.registry.ModEffects;
import net.goatmorreti.shadow_slave.abilities.aspect_abilities.AbstractAspectAbility;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;

public class PhantomControlAbility extends AbstractAspectAbility {
    public PhantomControlAbility() {
        super(
                "phantom_control",
                50,
                60,
                1,
                List.of(
                        new TechniqueRequirement("phantom_barrage", "phantom_control", 20, null),
                        new TechniqueRequirement("soul_wave", "phantom_control", 50, null),
                        new TechniqueRequirement("phantom_blades", "phantom_control", 100, null)
                )
        );
    }

    @Override
    public boolean canActivate(LivingEntity user) {
        return true;
    }

    @Override
    public void activate(LivingEntity user) {

    }

    @Override
    public void onInputStart(LivingEntity user) {
        if (canActivate(user) && hasEnoughSoulEssence(user) && !isOnCooldown(user)) {
            activate(user);
            doCooldown(user);
            drainSoulEssence(user);
        }
    }

    @Override public void onInputRelease(LivingEntity user, int heldTicks) {}
    @Override public void tick(LivingEntity user) {}
    @Override public void clientTick(LivingEntity user) {}
    @Override public void onStart(LivingEntity user) {}
    @Override public void onEnd(LivingEntity user) {}
    @Override public void onInputCancel(LivingEntity user) {}
}

