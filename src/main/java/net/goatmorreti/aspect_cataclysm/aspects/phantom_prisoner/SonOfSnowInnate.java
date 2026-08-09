package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class SonOfSnowInnate extends InnateAbilityDefinition {
    private static final int BOOST_DURATION_TICKS = 60;
    private static final String EXPIRY_TAG = "aspect_cataclysm:son_of_snow_expiry";

    public SonOfSnowInnate() {
        super("son_of_snow", "[Son of Snow]");
    }

    @Override
    public String getDescription() {
        return "Divine yet hollow - the last echo of Maledictus resists the soul's own touch, stronger still in the moment after a strike lands.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        boolean boosted = player.level().getGameTime() <= player.getPersistentData().getLong(EXPIRY_TAG);
        BonusHelper.addResistance(player, BonusRegistry.SOUL_RESISTANCE, boosted ? 0.8F : 0.5F);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity target) {
        if (attacker.level().isClientSide) return;
        attacker.getPersistentData().putLong(EXPIRY_TAG, attacker.level().getGameTime() + BOOST_DURATION_TICKS);
    }
}
