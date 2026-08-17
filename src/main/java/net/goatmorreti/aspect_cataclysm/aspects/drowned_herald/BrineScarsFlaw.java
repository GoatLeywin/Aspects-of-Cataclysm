package net.goatmorreti.aspect_cataclysm.aspects.drowned_herald;

import net.lostfromsleep.dots.aspects.flaw.FlawDefinition;
import net.lostfromsleep.dots.helpers.BonusHelper;
import net.lostfromsleep.dots.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class BrineScarsFlaw extends FlawDefinition {
    public BrineScarsFlaw() {
        super("brine_scars", "[Brine Scars]");
    }

    @Override
    public String getDescription() {
        return "Salt-cured skin that spent too long below the surface - out of the water, the cure turns brittle and flame finds it fast.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        BonusHelper.addVulnerability(player, BonusRegistry.FIRE_VULNERABILITY, player.isInWaterOrRain() ? 0.5F : 1.0F);
    }
}
