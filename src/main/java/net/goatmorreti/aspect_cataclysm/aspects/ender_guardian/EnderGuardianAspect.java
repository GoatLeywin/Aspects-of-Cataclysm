package net.goatmorreti.aspect_cataclysm.aspects.ender_guardian;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.shadow_slave.api.ElementAPI;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank.SoulRank;
import net.goatmorreti.shadow_slave.aspects.AspectRankTier;
import net.goatmorreti.shadow_slave.aspects.Element;
import net.goatmorreti.shadow_slave.aspects.ability.AspectAbilityKit;
import net.goatmorreti.shadow_slave.handlers.AspectNameHandler;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.Map;

public final class EnderGuardianAspect {
    public static final Element ELEMENT = ElementAPI.registerElement("void", "Void");

    private static final ResourceLocation CATACLYSMIC_VEIL_ATTRIBUTE = new ResourceLocation(AspectCataclysm.MODID, "cataclysmic_veil");

    private EnderGuardianAspect() {
    }

    public static void register() {
        ElementAPI.registerTiers(ELEMENT, List.of(
                new AspectRankTier(SoulRank.Sleeper, 100.0, 1.0, List.of(CATACLYSMIC_VEIL_ATTRIBUTE)),
                new AspectRankTier(SoulRank.Awakened, 250.0, 2.0, List.of(CATACLYSMIC_VEIL_ATTRIBUTE)),
                new AspectRankTier(SoulRank.Master, 1000.0, 5.0, List.of(CATACLYSMIC_VEIL_ATTRIBUTE))
        ));

        ElementAPI.registerFlaw(ELEMENT, "void_fracture", VoidFractureFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "unstable_lattice", UnstableLatticeFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "echoing_hollow", EchoingHollowFlaw::new);

        ElementAPI.registerInnateAbility(ELEMENT, "guardians_ward", GuardiansWardInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "null_composure", NullComposureInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "altar_bound", AltarBoundInnate::new);

        AspectNameHandler.register(ELEMENT,
                List.of("Void", "Hollow", "Altar", "Null", "Umbra", "Rift"),
                List.of("born", "warden", "watcher", "bound", "walker", "sealed"));

        ElementAPI.registerAbilityKit(ELEMENT, "ender_guardian_kit", () -> new AspectAbilityKit("ender_guardian_kit", Map.of(
                "void_beam", 0,
                "void_ward", 0,
                "null_pulse", 0,
                "altar_step", 1,
                "guardians_gaze", 1,
                "fracture_step", 1,
                "cataclysmic_beam", 2,
                "altars_judgment", 2,
                "voidwalkers_veil", 2
        )));
    }
}
