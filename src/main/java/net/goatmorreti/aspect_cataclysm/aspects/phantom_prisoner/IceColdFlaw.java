package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class IceColdFlaw extends FlawDefinition {
    public IceColdFlaw() {
        super("ice_cold", "[Ice Cold]");
    }

    @Override
    public String getDescription() {
        return "The Frosted Prison never let go - the last phantom burns easier than anyone else.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, BonusRegistry.FIRE_VULNERABILITY, 0.5F);
    }
}
