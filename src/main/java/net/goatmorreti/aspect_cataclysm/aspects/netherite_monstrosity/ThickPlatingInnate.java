package net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class ThickPlatingInnate extends InnateAbilityDefinition {
    private static final int BOOST_DURATION_TICKS = 40;
    private static final String EXPIRY_TAG = "aspect_cataclysm:thick_plating_expiry";

    public ThickPlatingInnate() {
        super("thick_plating", "[Thick Plating]");
    }

    @Override
    public String getDescription() {
        return "Bulk this heavy takes the sting out of anything that goes boom - adrenaline hardens the plating further the instant you land a blow.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        boolean boosted = player.level().getGameTime() <= player.getPersistentData().getLong(EXPIRY_TAG);
        BonusHelper.addResistance(player, BonusRegistry.BLAST_RESISTANCE, boosted ? 0.8F : 0.5F);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity target) {
        if (attacker.level().isClientSide) return;
        attacker.getPersistentData().putLong(EXPIRY_TAG, attacker.level().getGameTime() + BOOST_DURATION_TICKS);
    }
}
