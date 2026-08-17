package net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant;

import net.lostfromsleep.dots.aspects.innate.InnateAbilityDefinition;
import net.lostfromsleep.dots.playerdata.PlayerDataAttachments;
import net.lostfromsleep.dots.playerdata.SoulCoreComponent;
import net.lostfromsleep.dots.helpers.BonusHelper;
import net.lostfromsleep.dots.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class RemnantsEnduranceInnate extends InnateAbilityDefinition {
    private static final float LOW_ESSENCE_THRESHOLD = 0.2F;

    public RemnantsEnduranceInnate() {
        super("remnants_endurance", "[Remnant's Endurance]");
    }

    @Override
    public String getDescription() {
        return "Whatever the Ancient Remnant is, it doesn't die easy - your own soul holds tighter still the closer it gets to running dry.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        SoulCoreComponent soul = player.getData(PlayerDataAttachments.SOUL_CORE.get());
        boolean lowEssence = soul != null && soul.getMaxSoulEssence() > 0
                && soul.getSoulEssence() / soul.getMaxSoulEssence() < LOW_ESSENCE_THRESHOLD;

        BonusHelper.addResistance(player, BonusRegistry.SOUL_RESISTANCE, lowEssence ? 0.75F : 0.5F);
    }
}
