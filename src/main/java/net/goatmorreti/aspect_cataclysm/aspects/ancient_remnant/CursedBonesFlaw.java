package net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant;

import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

public class CursedBonesFlaw extends FlawDefinition {
    private static final int STACK_WINDOW_TICKS = 100; // 5s to keep escalating
    private static final int MAX_STACKS = 3;
    private static final float VULNERABILITY_PER_STACK = 0.25F;
    private static final String STACKS_TAG = "aspect_cataclysm:cursed_bones_stacks";
    private static final String EXPIRY_TAG = "aspect_cataclysm:cursed_bones_expiry";

    public CursedBonesFlaw() {
        super("cursed_bones", "[Cursed Bones]");
    }

    @Override
    public String getDescription() {
        return "Ages buried in the Cursed Pyramid left your bones dry and brittle - every hit you take leaves them more brittle still, and fire catches faster with each one.";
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

        BonusHelper.addVulnerability(player, BonusRegistry.FIRE_VULNERABILITY, data.getInt(STACKS_TAG) * VULNERABILITY_PER_STACK);
    }
}
