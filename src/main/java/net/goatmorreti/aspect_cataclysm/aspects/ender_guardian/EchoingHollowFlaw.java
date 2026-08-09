package net.goatmorreti.aspect_cataclysm.aspects.ender_guardian;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.world.entity.player.Player;

public class EchoingHollowFlaw extends FlawDefinition {
    public EchoingHollowFlaw() {
        super("echoing_hollow", "[Echoing Hollow]");
    }

    @Override
    public String getDescription() {
        return "The space you fractured never quite closed - sound pours through it and hits harder than it should.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.SOUND_VULNERABILITY, 1.0F);
    }
}
