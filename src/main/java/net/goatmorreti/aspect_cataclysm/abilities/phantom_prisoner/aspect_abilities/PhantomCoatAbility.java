package net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.aspect_abilities;

import net.goatmorreti.shadow_slave.abilities.aspect_abilities.AbstractAspectAbility;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank.SoulRank;
import net.goatmorreti.shadow_slave.capabilities.components.AspectComponent;
import net.goatmorreti.shadow_slave.capabilities.providers.AspectComponentProvider;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.goatmorreti.aspect_cataclysm.registry.ModEffects;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class PhantomCoatAbility extends AbstractAspectAbility {
    public PhantomCoatAbility() {
        super(
                "phantom_coat",
                50,
                60,
                1,
                List.of()
        );
    }

    @Override
    public boolean canActivate(LivingEntity user) {
        return true;
    }

    @Override
    public void activate(LivingEntity user) {
        if (user.hasEffect(ModEffects.SOUL_INFUSED.get())) {
            user.removeEffect(ModEffects.SOUL_INFUSED.get());
        } else {
            int amplifier = 0;

            if (user instanceof Player player) {
                AspectComponent aspectComponent = player.getCapability(AspectComponentProvider.ASPECT).orElse(null);
                if (aspectComponent != null && aspectComponent.getAspectRank() != null) {
                    SoulRank rank = aspectComponent.getAspectRank().getSoulRank();
                    amplifier = rank.ordinal() + 1; // Sleeper = 0 → amp 1, Awakened = 1 → amp 2, etc.
                }
            }

            user.addEffect(new MobEffectInstance(ModEffects.SOUL_INFUSED.get(), 3600, amplifier));
            drainSoulEssence(user);
        }
    }

    @Override
    public void onInputStart(LivingEntity user) {
        if (canActivate(user) && hasEnoughSoulEssence(user) && !isOnCooldown(user)) {
            activate(user);
            doCooldown(user);
        }
    }

    @Override public void onInputRelease(LivingEntity user, int heldTicks) {}
    @Override public void tick(LivingEntity user) {}
    @Override public void clientTick(LivingEntity user) {}
    @Override public void onStart(LivingEntity user) {}
    @Override public void onEnd(LivingEntity user) {}
    @Override public void onInputCancel(LivingEntity user) {}
}
