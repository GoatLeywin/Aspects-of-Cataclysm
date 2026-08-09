package net.goatmorreti.aspect_cataclysm.aspects.ender_guardian;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class GuardiansWardInnate extends InnateAbilityDefinition {
    private static final int BOOST_DURATION_TICKS = 60;
    private static final String EXPIRY_TAG = "aspect_cataclysm:guardians_ward_expiry";

    public GuardiansWardInnate() {
        super("guardians_ward", "[Guardian's Ward]");
    }

    @Override
    public String getDescription() {
        return "Something of the Altar of Void's own guardian watches over you - its light bites shallower now, and flares brighter the moment you land a blow.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        boolean boosted = player.level().getGameTime() <= player.getPersistentData().getLong(EXPIRY_TAG);
        BonusHelper.addResistance(player, BonusRegistry.CORRUPTION_RESISTANCE, boosted ? 0.8F : 0.5F);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity target) {
        if (attacker.level().isClientSide) return;
        attacker.getPersistentData().putLong(EXPIRY_TAG, attacker.level().getGameTime() + BOOST_DURATION_TICKS);
    }
}
