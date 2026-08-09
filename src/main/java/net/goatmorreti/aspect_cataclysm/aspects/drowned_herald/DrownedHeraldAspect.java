package net.goatmorreti.aspect_cataclysm.aspects.drowned_herald;

import net.goatmorreti.shadow_slave.api.ElementAPI;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank.SoulRank;
import net.goatmorreti.shadow_slave.aspects.AspectRankTier;
import net.goatmorreti.shadow_slave.aspects.Element;
import net.goatmorreti.shadow_slave.aspects.ability.AspectAbilityKit;
import net.goatmorreti.shadow_slave.handlers.AspectNameHandler;
import net.goatmorreti.shadow_slave.registry.AttributeRegistry;

import java.util.List;
import java.util.Map;

public final class DrownedHeraldAspect {
    public static final Element ELEMENT = ElementAPI.registerElement("water", "Water");

    private DrownedHeraldAspect() {
    }

    public static void register() {
        ElementAPI.registerTiers(ELEMENT, List.of(
                new AspectRankTier(SoulRank.Sleeper, 100.0, 1.0, List.of(AttributeRegistry.BATTLE_MASTER)),
                new AspectRankTier(SoulRank.Awakened, 250.0, 2.0, List.of(AttributeRegistry.BATTLE_MASTER))
        ));

        ElementAPI.registerFlaw(ELEMENT, "oceans_curse", OceansCurseFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "brine_scars", BrineScarsFlaw::new);
        ElementAPI.registerFlaw(ELEMENT, "undertow_ache", UndertowAcheFlaw::new);

        ElementAPI.registerInnateAbility(ELEMENT, "leviathans_blessing", LeviathansBlessingInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "tidal_ward", TidalWardInnate::new);
        ElementAPI.registerInnateAbility(ELEMENT, "depths_calling", DepthsCallingInnate::new);

        AspectNameHandler.register(ELEMENT,
                List.of("Tide", "Brine", "Depth", "Coral", "Undine", "Kelp"),
                List.of("born", "bound", "walker", "wraith", "caller", "ward"));

        ElementAPI.registerAbilityKit(ELEMENT, "drowned_herald_kit", () -> new AspectAbilityKit("drowned_herald_kit", Map.of(
                "call_the_deep", 0,
                "coral_ward", 0,
                "riptide_pull", 0,
                "tidal_tentacle", 1,
                "abyssal_grasp", 1,
                "leviathans_maw", 1
        )));
    }
}
