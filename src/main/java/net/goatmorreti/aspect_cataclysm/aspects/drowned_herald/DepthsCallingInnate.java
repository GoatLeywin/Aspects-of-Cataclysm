package net.goatmorreti.aspect_cataclysm.aspects.drowned_herald;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class DepthsCallingInnate extends InnateAbilityDefinition {
    public DepthsCallingInnate() {
        super("depths_calling", "[Depths Calling]");
    }

    @Override
    public String getDescription() {
        return "The drowned court's water never warms - the cold of the ocean floor stops being a threat, most of all once you're under it.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        BonusHelper.addResistance(player, BonusRegistry.ICE_RESISTANCE, player.isUnderWater() ? 0.85F : 0.5F);
    }
}
