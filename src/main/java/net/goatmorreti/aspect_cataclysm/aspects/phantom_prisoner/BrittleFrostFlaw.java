package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.world.entity.player.Player;

public class BrittleFrostFlaw extends FlawDefinition {
    public BrittleFrostFlaw() {
        super("brittle_frost", "[Brittle Frost]");
    }

    @Override
    public String getDescription() {
        return "Frozen through since the Frosted Prison - concussive force finds the cracks in you easily.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.BLAST_VULNERABILITY, 0.5F);
    }
}
