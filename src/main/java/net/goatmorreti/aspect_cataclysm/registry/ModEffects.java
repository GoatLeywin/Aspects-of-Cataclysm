package net.goatmorreti.aspect_cataclysm.registry;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.aspect_cataclysm.effects.PhantomFormEffect;
import net.goatmorreti.aspect_cataclysm.effects.SoulInfusedEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, AspectCataclysm.MODID);

    public static final DeferredHolder<MobEffect, MobEffect> SOUL_INFUSED =
            EFFECTS.register("soul_infused", SoulInfusedEffect::new);

    public static final DeferredHolder<MobEffect, MobEffect> PHANTOM_FORM =
            EFFECTS.register("phantom_form", PhantomFormEffect::new);

    public static void register(IEventBus modEventBus) {
        EFFECTS.register(modEventBus);
    }
}
