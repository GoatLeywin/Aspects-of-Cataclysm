package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.shadow_slave.api.ElementAPI;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank.SoulRank;
import net.goatmorreti.shadow_slave.aspects.AspectRankTier;
import net.goatmorreti.shadow_slave.aspects.Element;
import net.goatmorreti.shadow_slave.aspects.ability.AspectAbilityKit;
import net.goatmorreti.shadow_slave.handlers.AspectNameHandler;
import net.goatmorreti.shadow_slave.registry.AttributeRegistry;

import java.util.List;
import java.util.Map;

public final class PhantomPrisonerAspect {
    public static final Element ELEMENT = ElementAPI.registerElement("ice", "Ice");

    private PhantomPrisonerAspect() {
    }

    public static void register() {
        ElementAPI.registerTiers(ELEMENT, List.of(
                new AspectRankTier(SoulRank.Sleeper, 100.0, 1.0, List.of(AttributeRegistry.MARK_OF_DIVINITY)),
                new AspectRankTier(SoulRank.Awakened, 250.0, 2.0, List.of(AttributeRegistry.MARK_OF_DIVINITY)),
                new AspectRankTier(SoulRank.Master, 1000.0, 5.0, List.of(AttributeRegistry.MARK_OF_DIVINITY))
        ));

        ElementAPI.registerFlaw(ELEMENT, "ice_cold", IceColdFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "brittle_frost", BrittleFrostFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "hollow_resonance", HollowResonanceFlaw::new);

        ElementAPI.registerInnateAbility(ELEMENT, "son_of_snow", SonOfSnowInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "frozen_heart", FrozenHeartInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "undying_chill", UndyingChillInnate::new);

        AspectNameHandler.register(ELEMENT,
                List.of("Frost", "Rime", "Glacia", "Winter", "Hoar", "Sleet"),
                List.of("born", "bound", "wraith", "walker", "veil", "bane"));

        ElementAPI.registerAbilityKit(ELEMENT, "phantom_prisoner_kit", () -> new AspectAbilityKit("phantom_prisoner_kit", Map.ofEntries(
                Map.entry("phantom_coat", 0),
                Map.entry("frost_bite", 0),
                Map.entry("glacial_ward", 0),
                Map.entry("phantom_form", 1),
                Map.entry("winters_grasp", 1),
                Map.entry("hollow_stride", 1),
                Map.entry("phantom_control", 2),
                Map.entry("soul_king", 2),
                Map.entry("frozen_throne", 2)
        )));
    }
}
