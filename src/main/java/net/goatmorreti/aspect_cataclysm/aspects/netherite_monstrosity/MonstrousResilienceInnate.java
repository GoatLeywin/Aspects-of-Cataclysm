package net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity;

import net.lostfromsleep.dots.aspects.innate.InnateAbilityDefinition;
import net.lostfromsleep.dots.helpers.BonusHelper;
import net.lostfromsleep.dots.registry.BonusRegistry;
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
