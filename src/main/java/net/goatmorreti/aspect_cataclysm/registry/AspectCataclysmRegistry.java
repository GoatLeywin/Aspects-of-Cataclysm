package net.goatmorreti.aspect_cataclysm.registry;

import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.aspect_abilities.PhantomCoatAbility;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.aspect_abilities.PhantomControlAbility;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.aspect_abilities.SoulKingAbility;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.techniques.PhantomBladesTechnique;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.aspect_abilities.PhantomFormAbility;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.techniques.SoulWaveTechnique;
import net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner.PhantomPrisonerAwakened;
import net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner.PhantomPrisonerMaster;
import net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner.PhantomPrisonerSaint;
import net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner.PhantomPrisonerSleeper;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank;
import net.goatmorreti.shadow_slave.registry.AbilityRegistry;
import net.goatmorreti.shadow_slave.registry.AspectRankRegistry;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class AspectCataclysmRegistry {
    public static void registerAspects() {
        AspectRankRegistry.register("phantom_prisoner:sleeper", PhantomPrisonerSleeper::new);
        AspectRankRegistry.register("phantom_prisoner:awakened", PhantomPrisonerAwakened::new);
        AspectRankRegistry.register("phantom_prisoner:master", PhantomPrisonerMaster::new);
        AspectRankRegistry.register("phantom_prisoner:saint", PhantomPrisonerSaint::new);

        Map<Integer, Supplier<AbstractAspectRank>> phantomPrisonerRanks = new HashMap<>();
        phantomPrisonerRanks.put(0, PhantomPrisonerSleeper::new);
        phantomPrisonerRanks.put(1, PhantomPrisonerAwakened::new);
        phantomPrisonerRanks.put(2, PhantomPrisonerMaster::new);
        phantomPrisonerRanks.put(3, PhantomPrisonerSaint::new);

        AspectRankRegistry.registerAspectRankGroup("Phantom Prisoner", phantomPrisonerRanks);
    }

    public static void registerAbilties() {
        AbilityRegistry.register("phantom_coat", PhantomCoatAbility::new);
        AbilityRegistry.register("phantom_form", PhantomFormAbility::new);
        AbilityRegistry.register("phantom_control", PhantomControlAbility::new);
        AbilityRegistry.register("phantom_blades", PhantomBladesTechnique::new);
        AbilityRegistry.register("soul_wave", SoulWaveTechnique::new);
        AbilityRegistry.register("soul_king", SoulKingAbility::new);
    }
}
