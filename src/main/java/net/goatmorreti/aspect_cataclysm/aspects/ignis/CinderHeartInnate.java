package net.goatmorreti.aspect_cataclysm.aspects.ignis;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class CinderHeartInnate extends InnateAbilityDefinition {
    public CinderHeartInnate() {
        super("cinder_heart", "[Cinder Heart]");
    }

    @Override
    public String getDescription() {
        return "A coal of the hardest fire in the world burns in your chest and never truly goes out.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.FIRE_RESISTANCE, 0.5F);
    }
}
