package net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.capabilities.components.SoulCoreComponent;
import net.goatmorreti.shadow_slave.capabilities.providers.SoulCoreComponentProvider;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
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

        SoulCoreComponent soul = player.getCapability(SoulCoreComponentProvider.SOUL_CORE).orElse(null);
        boolean lowEssence = soul != null && soul.getMaxSoulEssence() > 0
                && soul.getSoulEssence() / soul.getMaxSoulEssence() < LOW_ESSENCE_THRESHOLD;

        BonusHelper.addResistance(player, BonusRegistry.SOUL_RESISTANCE, lowEssence ? 0.75F : 0.5F);
    }
}
