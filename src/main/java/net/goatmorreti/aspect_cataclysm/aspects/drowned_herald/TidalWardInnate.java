package net.goatmorreti.aspect_cataclysm.aspects.drowned_herald;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class TidalWardInnate extends InnateAbilityDefinition {
    public TidalWardInnate() {
        super("tidal_ward", "[Tidal Ward]");
    }

    @Override
    public String getDescription() {
        return "The deep swallows sound whole - a little of that hush follows you everywhere now.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.SOUND_RESISTANCE, 0.5F);
    }
}
