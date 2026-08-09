package net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class SunbakedHideInnate extends InnateAbilityDefinition {
    public SunbakedHideInnate() {
        super("sunbaked_hide", "[Sunbaked Hide]");
    }

    @Override
    public String getDescription() {
        return "Centuries under the desert sun left a hide that barely notices heat anymore - least of all under open sky in daylight.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        boolean underOpenSun = player.level().isDay() && player.level().canSeeSky(player.blockPosition());
        BonusHelper.addResistance(player, BonusRegistry.FIRE_RESISTANCE, underOpenSun ? 0.75F : 0.5F);
    }
}
