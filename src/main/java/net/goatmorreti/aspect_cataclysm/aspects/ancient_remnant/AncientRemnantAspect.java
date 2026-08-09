package net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant;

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

/**
 * Themed after the Ancient Remnant, the undead-like dinosaur boss of the Cursed Pyramid. Default
 * attribute is aspect_cataclysm's own cataclysmic_veil (see AspectCataclysmRegistry#registerAttributes) -
 * a curse this old wears the same resistance as any other Cataclysm boss magic.
 */
public final class AncientRemnantAspect {
    public static final Element ELEMENT = ElementAPI.registerElement("remnant", "Remnant");

    private static final ResourceLocation CATACLYSMIC_VEIL_ATTRIBUTE = new ResourceLocation(AspectCataclysm.MODID, "cataclysmic_veil");

    private AncientRemnantAspect() {
    }

    public static void register() {
        ElementAPI.registerTiers(ELEMENT, List.of(
                new AspectRankTier(SoulRank.Sleeper, 100.0, 1.0, List.of(CATACLYSMIC_VEIL_ATTRIBUTE)),
                new AspectRankTier(SoulRank.Awakened, 250.0, 2.0, List.of(CATACLYSMIC_VEIL_ATTRIBUTE)),
                new AspectRankTier(SoulRank.Master, 1000.0, 5.0, List.of(CATACLYSMIC_VEIL_ATTRIBUTE))
        ));

        ElementAPI.registerFlaw(ELEMENT, "cursed_bones", CursedBonesFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "hollow_marrow", HollowMarrowFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "unsteady_gait", UnsteadyGaitFlaw::new);

        ElementAPI.registerInnateAbility(ELEMENT, "remnants_endurance", RemnantsEnduranceInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "sunbaked_hide", SunbakedHideInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "ancient_calm", AncientCalmInnate::new);

        AspectNameHandler.register(ELEMENT,
                List.of("Bone", "Dust", "Tomb", "Sand", "Relic", "Husk"),
                List.of("born", "wraith", "walker", "risen", "bound", "wretch"));

        ElementAPI.registerAbilityKit(ELEMENT, "ancient_remnant_kit", () -> new AspectAbilityKit("ancient_remnant_kit", Map.ofEntries(
                Map.entry("ancient_spear_throw", 0),
                Map.entry("bone_ward", 0),
                Map.entry("sandveil", 0),
                Map.entry("cursed_grasp", 1),
                Map.entry("tomb_reach", 1),
                Map.entry("dust_step", 1),
                Map.entry("remnants_roar", 2),
                Map.entry("remnants_wrath", 2),
                Map.entry("eternal_guard", 2)
        )));
    }
}
