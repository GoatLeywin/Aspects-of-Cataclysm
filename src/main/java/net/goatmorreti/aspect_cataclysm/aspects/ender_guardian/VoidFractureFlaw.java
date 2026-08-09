package net.goatmorreti.aspect_cataclysm.aspects.ender_guardian;

import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

public class VoidFractureFlaw extends FlawDefinition {
    private static final int STACK_WINDOW_TICKS = 200; // 10s to keep escalating
    private static final int MAX_STACKS = 3;
    private static final float VULNERABILITY_PER_STACK = 0.33F;
    private static final float FALL_TRIGGER_DISTANCE = 3.0F;
    private static final String STACKS_TAG = "aspect_cataclysm:void_fracture_stacks";
    private static final String EXPIRY_TAG = "aspect_cataclysm:void_fracture_expiry";
    private static final String WAS_FALLING_TAG = "aspect_cataclysm:void_fracture_was_falling";

    public VoidFractureFlaw() {
        super("void_fracture", "[Void Fracture]");
    }

    @Override
    public String getDescription() {
        return "The Altar of Void left a crack in your footing - each real fall widens it, and falls hurt more with every successive landing.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        CompoundTag data = player.getPersistentData();
        long gameTime = player.level().getGameTime();

        boolean landedRealFall = data.getBoolean(WAS_FALLING_TAG) && player.fallDistance == 0;
        if (landedRealFall) {
            int stacks = gameTime <= data.getLong(EXPIRY_TAG) ? data.getInt(STACKS_TAG) + 1 : 1;
            stacks = Math.min(stacks, MAX_STACKS);
            data.putInt(STACKS_TAG, stacks);
            data.putLong(EXPIRY_TAG, gameTime + STACK_WINDOW_TICKS);
        } else if (gameTime > data.getLong(EXPIRY_TAG) && data.getInt(STACKS_TAG) > 0) {
            data.putInt(STACKS_TAG, 0);
        }

        data.putBoolean(WAS_FALLING_TAG, player.fallDistance > FALL_TRIGGER_DISTANCE);

        BonusHelper.addVulnerability(player, BonusRegistry.FALL_VULNERABILITY, data.getInt(STACKS_TAG) * VULNERABILITY_PER_STACK);
    }
}
