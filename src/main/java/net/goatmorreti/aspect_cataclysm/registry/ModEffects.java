package net.goatmorreti.aspect_cataclysm.registry;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.aspect_cataclysm.effects.SoulInfusedEffect;
import net.goatmorreti.aspect_cataclysm.effects.PhantomFormEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, AspectCataclysm.MODID);

    public static final RegistryObject<MobEffect> SOUL_INFUSED =
            EFFECTS.register("soul_infused", SoulInfusedEffect::new);

    public static final RegistryObject<MobEffect> PHANTOM_FORM =
            EFFECTS.register("phantom_form", PhantomFormEffect::new);

    public static void register(IEventBus modEventBus) {
        EFFECTS.register(modEventBus);
    }
}
