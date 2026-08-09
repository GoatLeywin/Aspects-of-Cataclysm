package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.capabilities.components.SoulCoreComponent;
import net.goatmorreti.shadow_slave.capabilities.providers.SoulCoreComponentProvider;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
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

        SoulCoreComponent soul = player.getCapability(SoulCoreComponentProvider.SOUL_CORE).orElse(null);
        boolean lowEssence = soul != null && soul.getMaxSoulEssence() > 0
                && soul.getSoulEssence() / soul.getMaxSoulEssence() < LOW_ESSENCE_THRESHOLD;

        BonusHelper.addResistance(player, BonusRegistry.WITHER_RESISTANCE, lowEssence ? 0.85F : 0.5F);
    }
}
