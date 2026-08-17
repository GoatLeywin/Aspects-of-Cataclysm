package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.lostfromsleep.dots.aspects.innate.InnateAbilityDefinition;
import net.lostfromsleep.dots.playerdata.PlayerDataAttachments;
import net.lostfromsleep.dots.playerdata.SoulCoreComponent;
import net.lostfromsleep.dots.helpers.BonusHelper;
import net.lostfromsleep.dots.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class UndyingChillInnate extends InnateAbilityDefinition {
    private static final float LOW_ESSENCE_THRESHOLD = 0.2F;

    public UndyingChillInnate() {
        super("undying_chill", "[Undying Chill]");
    }

    @Override
    public String getDescription() {
        return "A phantom doesn't rot - whatever eats away at the living passes you by, most of all once your soul essence runs low.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        SoulCoreComponent soul = player.getData(PlayerDataAttachments.SOUL_CORE.get());
        boolean lowEssence = soul != null && soul.getMaxSoulEssence() > 0
                && soul.getSoulEssence() / soul.getMaxSoulEssence() < LOW_ESSENCE_THRESHOLD;

        BonusHelper.addResistance(player, BonusRegistry.WITHER_RESISTANCE, lowEssence ? 0.85F : 0.5F);
    }
}
