package net.goatmorreti.aspect_cataclysm.aspects.ignis;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.world.entity.player.Player;

public class VolatileCombustionFlaw extends FlawDefinition {
    public VolatileCombustionFlaw() {
        super("volatile_combustion", "[Volatile Combustion]");
    }

    @Override
    public String getDescription() {
        return "Your body runs hot and brittle as cracked magma - concussive force finds the fault lines easily.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.SOUND_VULNERABILITY, 1.0F);
    }
}
