package net.goatmorreti.aspect_cataclysm.aspects.ignis;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.world.entity.player.Player;

import java.util.Random;

public class VolatileCombustionFlaw extends FlawDefinition {
    // Registration corrected from SOUND_VULNERABILITY to BLAST_VULNERABILITY - the description has
    // always talked about "concussive force", which is a blast concept, not a sound one.
    private static final float BLAST_VULNERABILITY = 1.0F;
    private static final float SELF_IGNITE_CHANCE = 0.25F;
    private static final int SELF_IGNITE_SECONDS = 2;

    private final Random random = new Random();

    public VolatileCombustionFlaw() {
        super("volatile_combustion", "[Volatile Combustion]");
    }

    @Override
    public String getDescription() {
        return "Your body runs hot and brittle as cracked magma - concussive force finds the fault lines easily, and taking a hit can set you off entirely.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.BLAST_VULNERABILITY, BLAST_VULNERABILITY);

        boolean justHit = player.hurtTime == player.hurtDuration && player.hurtTime > 0;
        if (justHit && random.nextFloat() < SELF_IGNITE_CHANCE) {
            player.setSecondsOnFire(SELF_IGNITE_SECONDS);
        }
    }
}
