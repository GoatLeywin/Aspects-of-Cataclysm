package net.goatmorreti.cataclysm_dawn_compat.registry;

import net.goatmorreti.cataclysm_dawn_compat.abilities.phantom_prisoner.PhantomBladesAbility;
import net.goatmorreti.cataclysm_dawn_compat.abilities.phantom_prisoner.SoulWaveAbility;
import net.goatmorreti.cataclysm_dawn_compat.aspects.phantom_prisoner.PhantomPrisonerSleeper;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank;
import net.goatmorreti.shadow_slave.registry.AspectAbilityRegistry;
import net.goatmorreti.shadow_slave.registry.AspectRankRegistry;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class AspectCataclysmRegistry {
    public static void registerAspects() {
        AspectRankRegistry.register("phantom_prisoner:sleeper", PhantomPrisonerSleeper::new);

        Map<Integer, Supplier<AbstractAspectRank>> maledictusRanks = new HashMap<>();
        maledictusRanks.put(0, PhantomPrisonerSleeper::new);

        AspectRankRegistry.registerAspectRankGroup("Phantom Prisoner", maledictusRanks);
    }

    public static void registerAbilties() {
        AspectAbilityRegistry.register("phantom_blades", PhantomBladesAbility::new);
        AspectAbilityRegistry.register("soul_wave", SoulWaveAbility::new);
    }
}
