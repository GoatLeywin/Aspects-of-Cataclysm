package net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity;

import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class ExposedSeamsFlaw extends FlawDefinition {
    public ExposedSeamsFlaw() {
        super("exposed_seams", "[Exposed Seams]");
    }

    @Override
    public String getDescription() {
        return "Plating this heavy leaves gaps at the joints, and fire finds them every time.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, BonusRegistry.FIRE_VULNERABILITY, 0.5F);
    }
}
