package net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.world.entity.player.Player;

public class HollowMarrowFlaw extends FlawDefinition {
    public HollowMarrowFlaw() {
        super("hollow_marrow", "[Hollow Marrow]");
    }

    @Override
    public String getDescription() {
        return "Bones hollowed out by centuries under the sand - sound rattles through them louder than it should.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.SOUND_VULNERABILITY, 1.0F);
    }
}
