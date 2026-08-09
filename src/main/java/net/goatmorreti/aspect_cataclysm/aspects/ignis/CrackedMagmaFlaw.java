package net.goatmorreti.aspect_cataclysm.aspects.ignis;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.world.entity.player.Player;

public class CrackedMagmaFlaw extends FlawDefinition {
    public CrackedMagmaFlaw() {
        super("cracked_magma", "[Cracked Magma]");
    }

    @Override
    public String getDescription() {
        return "A body cooled from molten stone hardens into something that shatters under concussive force.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.BLAST_VULNERABILITY, 0.5F);
    }
}
