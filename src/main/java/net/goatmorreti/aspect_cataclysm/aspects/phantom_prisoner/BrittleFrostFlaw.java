package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

public class BrittleFrostFlaw extends FlawDefinition {
    private static final int STACK_WINDOW_TICKS = 100; // 5s to keep escalating
    private static final int MAX_STACKS = 3;
    private static final float VULNERABILITY_PER_STACK = 0.25F;
    private static final String STACKS_TAG = "aspect_cataclysm:brittle_frost_stacks";
    private static final String EXPIRY_TAG = "aspect_cataclysm:brittle_frost_expiry";

    public BrittleFrostFlaw() {
        super("brittle_frost", "[Brittle Frost]");
    }

    @Override
    public String getDescription() {
        return "Frozen through since the Frosted Prison - every hit taken cracks you further, and concussive force finds those cracks faster with each blow.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        CompoundTag data = player.getPersistentData();
        long gameTime = player.level().getGameTime();

        boolean justHit = player.hurtTime == player.hurtDuration && player.hurtTime > 0;
        if (justHit) {
            int stacks = gameTime <= data.getLong(EXPIRY_TAG) ? data.getInt(STACKS_TAG) + 1 : 1;
            stacks = Math.min(stacks, MAX_STACKS);
            data.putInt(STACKS_TAG, stacks);
            data.putLong(EXPIRY_TAG, gameTime + STACK_WINDOW_TICKS);
        } else if (gameTime > data.getLong(EXPIRY_TAG) && data.getInt(STACKS_TAG) > 0) {
            data.putInt(STACKS_TAG, 0);
        }

        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.BLAST_VULNERABILITY, data.getInt(STACKS_TAG) * VULNERABILITY_PER_STACK);
    }
}
