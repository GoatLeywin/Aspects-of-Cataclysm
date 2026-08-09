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
        return "Netherite-hard flesh shrugs off the withering rot that eats away at anyone else - hardest of all when your back is against the wall.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        boolean lowHealth = player.getHealth() / player.getMaxHealth() < 0.3F;
        BonusHelper.addResistance(player, BonusRegistry.WITHER_RESISTANCE, lowHealth ? 0.85F : 0.5F);
    }
}
