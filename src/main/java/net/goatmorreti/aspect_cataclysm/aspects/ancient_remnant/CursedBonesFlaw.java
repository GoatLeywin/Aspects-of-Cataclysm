package net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant;

import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class CursedBonesFlaw extends FlawDefinition {
    public CursedBonesFlaw() {
        super("cursed_bones", "[Cursed Bones]");
    }

    @Override
    public String getDescription() {
        return "Ages buried in the Cursed Pyramid left your bones dry and brittle - fire catches faster than it should.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, BonusRegistry.FIRE_VULNERABILITY, 0.5F);
    }
}
