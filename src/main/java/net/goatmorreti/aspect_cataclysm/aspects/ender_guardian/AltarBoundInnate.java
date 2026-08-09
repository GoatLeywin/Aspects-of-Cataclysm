package net.goatmorreti.aspect_cataclysm.aspects.ender_guardian;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

public class AltarBoundInnate extends InnateAbilityDefinition {
    private static final double RADIUS = 8.0;
    private static final int CHECK_INTERVAL_TICKS = 20;
    private static final String UNDISTURBED_TAG = "aspect_cataclysm:altar_bound_undisturbed";

    public AltarBoundInnate() {
        super("altar_bound", "[Altar Bound]");
    }

    @Override
    public String getDescription() {
        return "Something that guards the Altar of Void this closely doesn't rot on its own schedule - least of all while its ward goes undisturbed.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        CompoundTag data = player.getPersistentData();
        if (player.tickCount % CHECK_INTERVAL_TICKS == 0) {
            long nearbyHostiles = player.level().getEntitiesOfClass(Mob.class,
                    player.getBoundingBox().inflate(RADIUS), Mob::isAlive).size();
            data.putBoolean(UNDISTURBED_TAG, nearbyHostiles == 0);
        }

        boolean undisturbed = data.getBoolean(UNDISTURBED_TAG);
        BonusHelper.addResistance(player, BonusRegistry.WITHER_RESISTANCE, undisturbed ? 0.8F : 0.5F);
    }
}
