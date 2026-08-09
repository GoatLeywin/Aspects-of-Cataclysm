package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class SonOfSnowInnate extends InnateAbilityDefinition {
    public SonOfSnowInnate() {
        super("son_of_snow", "[Son of Snow]");
    }

    @Override
    public String getDescription() {
        return "Divine yet hollow - the last echo of Maledictus resists the soul's own touch.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;
        BonusHelper.addResistance(player, BonusRegistry.SOUL_RESISTANCE, 0.5F);
    }
}
