package net.goatmorreti.aspect_cataclysm.aspects.drowned_herald;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class LeviathansBlessingInnate extends InnateAbilityDefinition {
    public LeviathansBlessingInnate() {
        super("leviathans_blessing", "[Leviathan's Blessing]");
    }

    @Override
    public String getDescription() {
        return "Something older than the ocean floor answered your tribute - corruption slides off you like water.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.CORRUPTION_RESISTANCE, 0.5F);
    }
}
