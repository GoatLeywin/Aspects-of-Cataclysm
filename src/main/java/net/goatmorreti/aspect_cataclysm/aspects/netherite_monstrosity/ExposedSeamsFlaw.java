package net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity;

import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

public class ExposedSeamsFlaw extends FlawDefinition {
    private static final int STACK_WINDOW_TICKS = 100; // 5s to keep escalating
    private static final int MAX_STACKS = 3;
    private static final float VULNERABILITY_PER_STACK = 0.25F;
    private static final String STACKS_TAG = "aspect_cataclysm:exposed_seams_stacks";
    private static final String EXPIRY_TAG = "aspect_cataclysm:exposed_seams_expiry";

    public ExposedSeamsFlaw() {
        super("exposed_seams", "[Exposed Seams]");
    }

    @Override
    public String getDescription() {
        return "Plating this heavy leaves gaps at the joints, and every hit taken widens them, letting fire find them faster with each successive blow.";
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
