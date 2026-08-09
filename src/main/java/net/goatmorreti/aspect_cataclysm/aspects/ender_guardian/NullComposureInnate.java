package net.goatmorreti.aspect_cataclysm.aspects.ender_guardian;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

public class NullComposureInnate extends InnateAbilityDefinition {
    private static final int BOOST_DURATION_TICKS = 60;
    private static final String EXPIRY_TAG = "aspect_cataclysm:null_composure_expiry";

    public NullComposureInnate() {
        super("null_composure", "[Null Composure]");
    }

    @Override
    public String getDescription() {
        return "Staring into the Altar of Void left your mind somewhere calmer than fear can reach - a mind that doesn't rattle when hit.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        CompoundTag data = player.getPersistentData();
        long gameTime = player.level().getGameTime();

        boolean justHit = player.hurtTime == player.hurtDuration && player.hurtTime > 0;
        if (justHit) {
            data.putLong(EXPIRY_TAG, gameTime + BOOST_DURATION_TICKS);
        }

        boolean boosted = gameTime <= data.getLong(EXPIRY_TAG);
        BonusHelper.addResistance(player, BonusRegistry.MIND_RESISTANCE, boosted ? 0.85F : 0.5F);
    }
}
