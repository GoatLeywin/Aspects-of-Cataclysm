package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class UndyingChillInnate extends InnateAbilityDefinition {
    public UndyingChillInnate() {
        super("undying_chill", "[Undying Chill]");
    }

    @Override
    public String getDescription() {
        return "A phantom doesn't rot - whatever eats away at the living passes you by.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.WITHER_RESISTANCE, 0.5F);
    }
}
