package net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class IronWillInnate extends InnateAbilityDefinition {
    public IronWillInnate() {
        super("iron_will", "[Iron Will]");
    }

    @Override
    public String getDescription() {
        return "A mind as unmoving as netherite plating - fear and confusion just slide off.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.MIND_RESISTANCE, 0.5F);
    }
}
