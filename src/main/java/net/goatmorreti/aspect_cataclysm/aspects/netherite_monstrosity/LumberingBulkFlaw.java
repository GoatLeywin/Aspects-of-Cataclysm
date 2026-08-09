package net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.world.entity.player.Player;

public class LumberingBulkFlaw extends FlawDefinition {
    public LumberingBulkFlaw() {
        super("lumbering_bulk", "[Lumbering Bulk]");
    }

    @Override
    public String getDescription() {
        return "A body built like the Netherite Monstrosity's own bulk is a bigger target for anything that goes boom.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.BLAST_VULNERABILITY, 1.0F);
    }
}
