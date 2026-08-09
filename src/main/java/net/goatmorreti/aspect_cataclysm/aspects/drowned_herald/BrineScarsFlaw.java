package net.goatmorreti.aspect_cataclysm.aspects.drowned_herald;

import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class BrineScarsFlaw extends FlawDefinition {
    public BrineScarsFlaw() {
        super("brine_scars", "[Brine Scars]");
    }

    @Override
    public String getDescription() {
        return "Salt-cured skin that spent too long below the surface - flame finds it faster than it should.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, BonusRegistry.FIRE_VULNERABILITY, 0.5F);
    }
}
