package net.goatmorreti.aspect_cataclysm.aspects.ender_guardian;

import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class VoidFractureFlaw extends FlawDefinition {
    public VoidFractureFlaw() {
        super("void_fracture", "[Void Fracture]");
    }

    @Override
    public String getDescription() {
        return "The Altar of Void left a crack in your footing - the ground never feels quite solid, and falls hurt more for it.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, BonusRegistry.FALL_VULNERABILITY, 1.0F);
    }
}
