package net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class AncientCalmInnate extends InnateAbilityDefinition {
    public AncientCalmInnate() {
        super("ancient_calm", "[Ancient Calm]");
    }

    @Override
    public String getDescription() {
        return "Something that's slept under a pyramid for centuries doesn't startle easily anymore.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.MIND_RESISTANCE, 0.5F);
    }
}
