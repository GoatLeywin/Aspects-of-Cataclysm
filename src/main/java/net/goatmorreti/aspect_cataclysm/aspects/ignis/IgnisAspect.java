package net.goatmorreti.aspect_cataclysm.aspects.ignis;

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

public final class IgnisAspect {
    public static final Element ELEMENT = ElementAPI.registerElement("fire", "Fire");

    private static final ResourceLocation IGNIS_EMBER_ATTRIBUTE = new ResourceLocation(AspectCataclysm.MODID, "ignis_ember");

    private IgnisAspect() {
    }

    public static void register() {
        ElementAPI.registerTiers(ELEMENT, List.of(
                new AspectRankTier(SoulRank.Sleeper, 100.0, 1.0, List.of(IGNIS_EMBER_ATTRIBUTE)),
                new AspectRankTier(SoulRank.Awakened, 250.0, 2.0, List.of(IGNIS_EMBER_ATTRIBUTE)),
                new AspectRankTier(SoulRank.Master, 1000.0, 5.0, List.of(IGNIS_EMBER_ATTRIBUTE)),
                new AspectRankTier(SoulRank.Saint, 5000.0, 20.0, List.of(IGNIS_EMBER_ATTRIBUTE))
        ));

        ElementAPI.registerFlaw(ELEMENT, "volatile_combustion", VolatileCombustionFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "cracked_magma", CrackedMagmaFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "ashen_frailty", AshenFrailtyFlaw::new);

        ElementAPI.registerInnateAbility(ELEMENT, "cinder_heart", CinderHeartInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "molten_will", MoltenWillInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "forgefire_lungs", ForgefireLungsInnate::new);

        AspectNameHandler.register(ELEMENT,
                List.of("Ember", "Cinder", "Magma", "Ash", "Pyre", "Scorch"),
                List.of("born", "wrought", "kindled", "forged", "scarred", "wreathed"));

        ElementAPI.registerAbilityKit(ELEMENT, "ignis_kit", () -> new AspectAbilityKit("ignis_kit", Map.ofEntries(
                Map.entry("infernal_barrage", 0),
                Map.entry("ember_shield", 0),
                Map.entry("cinder_step", 0),
                Map.entry("scorching_grip", 1),
                Map.entry("ashfall", 1),
                Map.entry("heatwave", 1),
                Map.entry("molten_wake", 2),
                Map.entry("magma_burst", 2),
                Map.entry("flare_dash", 2),
                Map.entry("cataclysmic_pyre", 3),
                Map.entry("phoenix_ember", 3),
                Map.entry("infernos_wrath", 3)
        )));
    }
}
