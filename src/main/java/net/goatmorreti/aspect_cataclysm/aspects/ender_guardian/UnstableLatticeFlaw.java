package net.goatmorreti.aspect_cataclysm.aspects.ender_guardian;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.world.entity.player.Player;

public class UnstableLatticeFlaw extends FlawDefinition {
    public UnstableLatticeFlaw() {
        super("unstable_lattice", "[Unstable Lattice]");
    }

    @Override
    public String getDescription() {
        return "Whatever the Altar of Void rebuilt you out of doesn't hold together well under concussive force - worst of all with nothing solid underfoot.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        boolean airborne = !player.onGround() && !player.isInWater();
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.BLAST_VULNERABILITY, airborne ? 0.85F : 0.5F);
    }
}
