package net.goatmorreti.cataclysm_dawn_compat.registry;

import net.goatmorreti.cataclysm_dawn_compat.abilities.maledictus.PhantomBladesAbility;
import net.goatmorreti.cataclysm_dawn_compat.abilities.maledictus.SoulWaveAbility;
import net.goatmorreti.cataclysm_dawn_compat.aspects.maledictus.MaledictusSleeper;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank;
import net.goatmorreti.shadow_slave.registry.AspectAbilityRegistry;
import net.goatmorreti.shadow_slave.registry.AspectRankRegistry;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class AspectCataclysmRegistry {
    public static void registerAspects() {
        AspectRankRegistry.register("maledictus:sleeper", MaledictusSleeper::new);

        Map<Integer, Supplier<AbstractAspectRank>> maledictusRanks = new HashMap<>();
        maledictusRanks.put(0, MaledictusSleeper::new);

        AspectRankRegistry.registerAspectRankGroup("Maledictus", maledictusRanks);
    }

    public static void registerAbilties() {
        AspectAbilityRegistry.register("phantom_blades", PhantomBladesAbility::new);
        AspectAbilityRegistry.register("soul_wave", SoulWaveAbility::new);
    }
}
