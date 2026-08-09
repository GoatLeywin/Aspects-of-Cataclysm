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
        return "A body built like the Netherite Monstrosity's own bulk is a bigger target for anything that goes boom - easiest to hit while standing still.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        boolean stationary = player.getDeltaMovement().horizontalDistanceSqr() < 0.001;
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.BLAST_VULNERABILITY, stationary ? 0.85F : 0.5F);
    }
}
