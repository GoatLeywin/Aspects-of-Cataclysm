package net.goatmorreti.aspect_cataclysm.aspects.ender_guardian;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class GuardiansWardInnate extends InnateAbilityDefinition {
    public GuardiansWardInnate() {
        super("guardians_ward", "[Guardian's Ward]");
    }

    @Override
    public String getDescription() {
        return "Something of the Altar of Void's own guardian watches over you - its light bites shallower now.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.CORRUPTION_RESISTANCE, 0.5F);
    }
}
