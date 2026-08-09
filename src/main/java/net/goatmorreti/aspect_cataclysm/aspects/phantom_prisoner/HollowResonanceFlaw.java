package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.world.entity.player.Player;

public class HollowResonanceFlaw extends FlawDefinition {
    public HollowResonanceFlaw() {
        super("hollow_resonance", "[Hollow Resonance]");
    }

    @Override
    public String getDescription() {
        return "A phantom's body is mostly empty space - sound passes straight through and hits harder for it.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.SOUND_VULNERABILITY, 1.0F);
    }
}
