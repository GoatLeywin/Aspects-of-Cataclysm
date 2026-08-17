package net.goatmorreti.aspect_cataclysm.effects;

import net.goatmorreti.aspect_cataclysm.registry.ModEffects;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;

/**
 * Resets noPhysics when Phantom Form ends, replacing the old removeAttributeModifiers(Entity,
 * AttributeMap, int) override - that signature dropped its LivingEntity/amplifier params in 1.21,
 * so this can no longer happen inside MobEffect itself (same gap dots' own SleepyEffect hit).
 */
public final class PhantomFormEffectListener {

    private PhantomFormEffectListener() {
    }

    public static void register(IEventBus neoForgeEventBus) {
        neoForgeEventBus.addListener(PhantomFormEffectListener::onEffectRemoved);
        neoForgeEventBus.addListener(PhantomFormEffectListener::onEffectExpired);
    }

    private static void onEffectRemoved(MobEffectEvent.Remove event) {
        if (event.getEffect().is(ModEffects.PHANTOM_FORM.getKey())) {
            resetPhysics(event.getEntity());
        }
    }

    private static void onEffectExpired(MobEffectEvent.Expired event) {
        if (event.getEffectInstance() != null && event.getEffectInstance().getEffect().is(ModEffects.PHANTOM_FORM.getKey())) {
            resetPhysics(event.getEntity());
        }
    }

    private static void resetPhysics(LivingEntity entity) {
        entity.noPhysics = false;
    }
}
