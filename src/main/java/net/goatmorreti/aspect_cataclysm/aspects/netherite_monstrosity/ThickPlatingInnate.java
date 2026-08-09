package net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class ThickPlatingInnate extends InnateAbilityDefinition {
    public ThickPlatingInnate() {
        super("thick_plating", "[Thick Plating]");
    }

    @Override
    public String getDescription() {
        return "Bulk this heavy takes the sting out of anything that goes boom.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.BLAST_RESISTANCE, 0.5F);
    }
}
