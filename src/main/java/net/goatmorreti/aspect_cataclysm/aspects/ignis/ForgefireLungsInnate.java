package net.goatmorreti.aspect_cataclysm.aspects.ignis;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class ForgefireLungsInnate extends InnateAbilityDefinition {
    public ForgefireLungsInnate() {
        super("forgefire_lungs", "[Forgefire Lungs]");
    }

    @Override
    public String getDescription() {
        return "Breathing forge-smoke long enough hardens something in you that rot can't touch anymore - least of all while you're aflame.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        BonusHelper.addResistance(player, BonusRegistry.WITHER_RESISTANCE, player.isOnFire() ? 0.85F : 0.5F);
    }
}
