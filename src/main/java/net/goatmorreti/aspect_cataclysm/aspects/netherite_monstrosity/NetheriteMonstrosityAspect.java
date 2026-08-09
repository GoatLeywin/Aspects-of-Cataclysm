package net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity;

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
 * Themed after the Netherite Monstrosity - per Cataclysm's own wiki "considered to be the weakest
 * of all bosses" and "intended to be fought after the Ender Dragon," i.e. an entry-level boss.
 * This Element matches that with the shortest tier table of any aspect_cataclysm Aspect
 * (Sleeper..Awakened only) and its default attribute is aspect_cataclysm's own monstrous_hide
 * (see AspectCataclysmRegistry#registerAttributes).
 */
public final class NetheriteMonstrosityAspect {
    public static final Element ELEMENT = ElementAPI.registerElement("monstrosity", "Monstrosity");

    private static final ResourceLocation MONSTROUS_HIDE_ATTRIBUTE = new ResourceLocation(AspectCataclysm.MODID, "monstrous_hide");

    private NetheriteMonstrosityAspect() {
    }

    public static void register() {
        ElementAPI.registerTiers(ELEMENT, List.of(
                new AspectRankTier(SoulRank.Sleeper, 120.0, 1.0, List.of(MONSTROUS_HIDE_ATTRIBUTE)),
                new AspectRankTier(SoulRank.Awakened, 280.0, 2.0, List.of(MONSTROUS_HIDE_ATTRIBUTE))
        ));

        ElementAPI.registerFlaw(ELEMENT, "lumbering_bulk", LumberingBulkFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "creaking_joints", CreakingJointsFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "exposed_seams", ExposedSeamsFlaw::new);

        ElementAPI.registerInnateAbility(ELEMENT, "monstrous_resilience", MonstrousResilienceInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "iron_will", IronWillInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "thick_plating", ThickPlatingInnate::new);

        AspectNameHandler.register(ELEMENT,
                List.of("Iron", "Bulk", "Ruin", "Husk", "Slag", "Bone"),
                List.of("hide", "wrought", "clad", "born", "forged", "wall"));

        ElementAPI.registerAbilityKit(ELEMENT, "netherite_monstrosity_kit", () -> new AspectAbilityKit("netherite_monstrosity_kit", Map.of(
                "monstrous_slam", 0,
                "iron_bulwark", 0,
                "heavy_footing", 0,
                "infernal_surge", 1,
                "molten_fists", 1,
                "wrecking_charge", 1
        )));
    }
}
