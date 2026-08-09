package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class FrozenHeartInnate extends InnateAbilityDefinition {
    public FrozenHeartInnate() {
        super("frozen_heart", "[Frozen Heart]");
    }

    @Override
    public String getDescription() {
        return "The frost that sealed Maledictus away runs in you too, and the cold simply stops touching you - hardest of all when your back is against the wall.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        boolean lowHealth = player.getHealth() / player.getMaxHealth() < 0.3F;
        BonusHelper.addResistance(player, BonusRegistry.ICE_RESISTANCE, lowHealth ? 0.85F : 0.5F);
    }
}
