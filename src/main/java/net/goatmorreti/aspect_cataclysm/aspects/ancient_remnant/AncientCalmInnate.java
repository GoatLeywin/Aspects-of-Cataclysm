package net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

public class AncientCalmInnate extends InnateAbilityDefinition {
    private static final int UNDISTURBED_TICKS = 100; // 5s without taking damage
    private static final String LAST_HIT_TAG = "aspect_cataclysm:ancient_calm_last_hit";

    public AncientCalmInnate() {
        super("ancient_calm", "[Ancient Calm]");
    }

    @Override
    public String getDescription() {
        return "Something that's slept under a pyramid for centuries doesn't startle easily anymore - calm requires being left undisturbed.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        CompoundTag data = player.getPersistentData();
        long gameTime = player.level().getGameTime();

        boolean justHit = player.hurtTime == player.hurtDuration && player.hurtTime > 0;
        if (justHit) {
            data.putLong(LAST_HIT_TAG, gameTime);
        }

        boolean undisturbed = gameTime - data.getLong(LAST_HIT_TAG) >= UNDISTURBED_TICKS;
        BonusHelper.addResistance(player, BonusRegistry.MIND_RESISTANCE, undisturbed ? 0.5F : 0F);
    }
}
