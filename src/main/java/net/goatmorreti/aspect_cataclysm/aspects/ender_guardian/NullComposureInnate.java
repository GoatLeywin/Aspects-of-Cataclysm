package net.goatmorreti.aspect_cataclysm.aspects.ender_guardian;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class NullComposureInnate extends InnateAbilityDefinition {
    public NullComposureInnate() {
        super("null_composure", "[Null Composure]");
    }

    @Override
    public String getDescription() {
        return "Staring into the Altar of Void left your mind somewhere calmer than fear can reach.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.MIND_RESISTANCE, 0.5F);
    }
}
