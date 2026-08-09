package net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity;

import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class CreakingJointsFlaw extends FlawDefinition {
    public CreakingJointsFlaw() {
        super("creaking_joints", "[Creaking Joints]");
    }

    @Override
    public String getDescription() {
        return "All that netherite bulk doesn't land soft - falls hit harder than they should, worse still coming down from a sprinting leap.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        boolean sprintJumping = player.isSprinting() && !player.onGround();
        BonusHelper.addVulnerability(player, BonusRegistry.FALL_VULNERABILITY, sprintJumping ? 0.85F : 0.5F);
    }
}
