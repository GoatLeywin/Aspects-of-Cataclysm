package net.goatmorreti.aspect_cataclysm.aspects.drowned_herald;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

public class OceansCurseFlaw extends FlawDefinition {
    private static final float BASE_BLAST_VULNERABILITY = 0.5F;
    private static final float SOUND_VULNERABILITY = 2.0F;
    private static final int TICKS_PER_STEP = 100;
    private static final float BLAST_VULNERABILITY_PER_STEP = 0.15F;
    private static final float MAX_BONUS_BLAST_VULNERABILITY = 0.5F;
    private static final String DRY_TICKS_TAG = "aspect_cataclysm:oceans_curse_dry_ticks";

    public OceansCurseFlaw() {
        super("oceans_curse", "[Ocean's Curse]");
    }

    @Override
    public String getDescription() {
        return "What the drowned court claimed never truly lets go - blasts and sound bite deeper, worse the longer you stay away from the water.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        CompoundTag data = player.getPersistentData();
        int dryTicks = player.isInWaterOrRain() ? 0 : data.getInt(DRY_TICKS_TAG) + 1;
        data.putInt(DRY_TICKS_TAG, dryTicks);

        float bonus = Math.min((dryTicks / TICKS_PER_STEP) * BLAST_VULNERABILITY_PER_STEP, MAX_BONUS_BLAST_VULNERABILITY);
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.BLAST_VULNERABILITY, BASE_BLAST_VULNERABILITY + bonus);
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.SOUND_VULNERABILITY, SOUND_VULNERABILITY);
    }
}
