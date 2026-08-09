package net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class RemnantsEnduranceInnate extends InnateAbilityDefinition {
    public RemnantsEnduranceInnate() {
        super("remnants_endurance", "[Remnant's Endurance]");
    }

    @Override
    public String getDescription() {
        return "Whatever the Ancient Remnant is, it doesn't die easy - your own soul holds the same way.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.SOUL_RESISTANCE, 0.5F);
    }
}
