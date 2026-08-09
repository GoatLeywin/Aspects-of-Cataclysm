package net.goatmorreti.aspect_cataclysm.aspects.drowned_herald;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.world.entity.player.Player;

public class OceansCurseFlaw extends FlawDefinition {
    public OceansCurseFlaw() {
        super("oceans_curse", "[Ocean's Curse]");
    }

    @Override
    public String getDescription() {
        return "What the drowned court claimed never truly lets go - blasts and sound bite deeper.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.BLAST_VULNERABILITY, 0.5F);
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.SOUND_VULNERABILITY, 2.0F);
    }
}
