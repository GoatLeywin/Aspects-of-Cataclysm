package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class IceColdFlaw extends FlawDefinition {
    private static final int DORMANT_TICKS = 200; // 10s without casting

    public IceColdFlaw() {
        super("ice_cold", "[Ice Cold]");
    }

    @Override
    public String getDescription() {
        return "The Frosted Prison never let go - the last phantom burns easier than anyone else, and the chill deepens the longer it goes without drawing on its power.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        long gameTime = player.level().getGameTime();
        long lastCast = player.getPersistentData().getLong("aspect_cataclysm:ice_cold_last_cast");
        boolean dormant = gameTime - lastCast > DORMANT_TICKS;

        BonusHelper.addVulnerability(player, BonusRegistry.FIRE_VULNERABILITY, dormant ? 0.9F : 0.5F);
    }

    @Override
    public void onAbilityActivated(Player player) {
        if (player.level().isClientSide) return;
        player.getPersistentData().putLong("aspect_cataclysm:ice_cold_last_cast", player.level().getGameTime());
    }
}
