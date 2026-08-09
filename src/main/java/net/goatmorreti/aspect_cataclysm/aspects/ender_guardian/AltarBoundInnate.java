package net.goatmorreti.aspect_cataclysm.aspects.ender_guardian;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class AltarBoundInnate extends InnateAbilityDefinition {
    public AltarBoundInnate() {
        super("altar_bound", "[Altar Bound]");
    }

    @Override
    public String getDescription() {
        return "Something that guards the Altar of Void this closely doesn't rot on its own schedule.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.WITHER_RESISTANCE, 0.5F);
    }
}
