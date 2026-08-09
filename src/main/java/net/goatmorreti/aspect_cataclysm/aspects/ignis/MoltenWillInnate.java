package net.goatmorreti.aspect_cataclysm.aspects.ignis;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class MoltenWillInnate extends InnateAbilityDefinition {
    public MoltenWillInnate() {
        super("molten_will", "[Molten Will]");
    }

    @Override
    public String getDescription() {
        return "The hardest fight in the world left something behind that shrugs off boss magic like it's nothing.";
    }

    @Override
    public void tick(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.CORRUPTION_RESISTANCE, 0.5F);
    }
}
