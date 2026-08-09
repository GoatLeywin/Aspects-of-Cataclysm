package net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

public class IronWillInnate extends InnateAbilityDefinition {
    private static final int SURROUND_THRESHOLD = 3;
    private static final double RADIUS = 6.0;
    private static final int CHECK_INTERVAL_TICKS = 100;
    private static final String SURROUNDED_TAG = "aspect_cataclysm:iron_will_surrounded";

    public IronWillInnate() {
        super("iron_will", "[Iron Will]");
    }

    @Override
    public String getDescription() {
        return "A mind as unmoving as netherite plating - fear and confusion just slide off, hardest of all when you're surrounded.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        CompoundTag data = player.getPersistentData();
        if (player.tickCount % CHECK_INTERVAL_TICKS == 0) {
            long nearbyHostiles = player.level().getEntitiesOfClass(Mob.class,
                    player.getBoundingBox().inflate(RADIUS), Mob::isAlive).size();
            data.putBoolean(SURROUNDED_TAG, nearbyHostiles >= SURROUND_THRESHOLD);
        }

        boolean surrounded = data.getBoolean(SURROUNDED_TAG);
        BonusHelper.addResistance(player, BonusRegistry.MIND_RESISTANCE, surrounded ? 0.85F : 0.5F);
    }
}
