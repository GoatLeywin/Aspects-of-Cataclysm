package net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant;

import net.lostfromsleep.dots.aspects.flaw.FlawDefinition;
import net.lostfromsleep.dots.helpers.BonusHelper;
import net.lostfromsleep.dots.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class UnsteadyGaitFlaw extends FlawDefinition {
    public UnsteadyGaitFlaw() {
        super("unsteady_gait", "[Unsteady Gait]");
    }

    @Override
    public String getDescription() {
        return "Ages buried under the pyramid left a stiffness in the joints - falls land wrong every time, worse still at a sprint.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        BonusHelper.addVulnerability(player, BonusRegistry.FALL_VULNERABILITY, player.isSprinting() ? 0.75F : 0.5F);
    }
}
