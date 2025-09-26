package net.goatmorreti.aspect_cataclysm.registry;

import com.github.L_Ender.cataclysm.util.CMDamageTypes;
import net.goatmorreti.aspect_cataclysm.abilities.drowned_herald.aspect_abilities.CallTheDeepAbility;
import net.goatmorreti.aspect_cataclysm.abilities.drowned_herald.aspect_abilities.TidalTentacleAbility;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.aspect_abilities.PhantomCoatAbility;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.aspect_abilities.PhantomControlAbility;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.aspect_abilities.SoulKingAbility;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.techniques.PhantomBarrageTechnique;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.techniques.PhantomBladesTechnique;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.aspect_abilities.PhantomFormAbility;
import net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.techniques.SoulWaveTechnique;
import net.goatmorreti.aspect_cataclysm.aspects.drowned_herald.DrownedHeraldSleeper;
import net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner.PhantomPrisonerAwakened;
import net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner.PhantomPrisonerMaster;
import net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner.PhantomPrisonerSaint;
import net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner.PhantomPrisonerSleeper;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.AbilityRegistry;
import net.goatmorreti.shadow_slave.registry.AspectRankRegistry;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.damagesource.DamageTypes;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class AspectCataclysmRegistry {
    public static final String SOUND_VULNERABILITY = "sound_vulnerability";
    public static final String BLAST_VULNERABILITY = "blast_vulnerability";

    public static void registerAspects() {
        AspectRankRegistry.register("phantom_prisoner:sleeper", PhantomPrisonerSleeper::new);
        AspectRankRegistry.register("phantom_prisoner:awakened", PhantomPrisonerAwakened::new);
        AspectRankRegistry.register("phantom_prisoner:master", PhantomPrisonerMaster::new);
        AspectRankRegistry.register("phantom_prisoner:saint", PhantomPrisonerSaint::new);
        AspectRankRegistry.register("drowned_herald:sleeper", DrownedHeraldSleeper::new);

        Map<Integer, Supplier<AbstractAspectRank>> phantomPrisonerRanks = new HashMap<>();
        phantomPrisonerRanks.put(0, PhantomPrisonerSleeper::new);
        phantomPrisonerRanks.put(1, PhantomPrisonerAwakened::new);
        phantomPrisonerRanks.put(2, PhantomPrisonerMaster::new);
        phantomPrisonerRanks.put(3, PhantomPrisonerSaint::new);
        Map<Integer, Supplier<AbstractAspectRank>> drownedHeraldRanks = new HashMap<>();
        drownedHeraldRanks.put(0, DrownedHeraldSleeper::new);

        AspectRankRegistry.registerAspectRankGroup("Phantom Prisoner", phantomPrisonerRanks);
        AspectRankRegistry.registerAspectRankGroup("Drowned Herald", drownedHeraldRanks);
    }

    public static void registerAbilties() {
        AbilityRegistry.register("phantom_coat", PhantomCoatAbility::new);
        AbilityRegistry.register("phantom_form", PhantomFormAbility::new);
        AbilityRegistry.register("phantom_control", PhantomControlAbility::new);
        AbilityRegistry.register("phantom_blades", PhantomBladesTechnique::new);
        AbilityRegistry.register("soul_wave", SoulWaveTechnique::new);
        AbilityRegistry.register("phantom_barrage", PhantomBarrageTechnique::new);
        AbilityRegistry.register("soul_king", SoulKingAbility::new);

        AbilityRegistry.register("tidal_tentacle", TidalTentacleAbility::new);
        AbilityRegistry.register("call_the_deep", CallTheDeepAbility::new);
    }

    public static void registerBonuses() {
        BonusRegistry.addVulnerabilityType(AspectCataclysmRegistry.BLAST_VULNERABILITY, DamageTypes.EXPLOSION, DamageTypes.PLAYER_EXPLOSION, DamageTypes.FIREWORKS);
        BonusRegistry.addVulnerabilityType(AspectCataclysmRegistry.SOUND_VULNERABILITY, DamageTypes.SONIC_BOOM);

        BonusRegistry.addResistanceType(BonusRegistry.CORRUPTION_RESISTANCE, CMDamageTypes.ABYSSAL_BURN);
        BonusRegistry.addResistanceType(BonusRegistry.CORRUPTION_RESISTANCE, CMDamageTypes.FLAME_STRIKE, CMDamageTypes.DEATHLASER, CMDamageTypes.LASER);
        BonusRegistry.addResistanceType(BonusRegistry.SOUL_RESISTANCE, CMDamageTypes.MALEDICTIO, CMDamageTypes.MALEDICTIO_ANIMA, CMDamageTypes.MALEDICTIO_SAGITTA, CMDamageTypes.MALEDICTIO_MAGICAE);
    }
}
