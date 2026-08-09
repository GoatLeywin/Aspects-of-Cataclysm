package net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class MonstrousResilienceInnate extends InnateAbilityDefinition {
    public MonstrousResilienceInnate() {
        super("monstrous_resilience", "[Monstrous Resilience]");
    }

    @Override
    public String getDescription() {
        return "Netherite-hard flesh shrugs off the withering rot that eats away at anyone else.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.WITHER_RESISTANCE, 0.5F);
    }
}
