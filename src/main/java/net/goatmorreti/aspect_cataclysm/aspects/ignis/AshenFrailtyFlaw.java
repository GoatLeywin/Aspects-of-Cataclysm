package net.goatmorreti.aspect_cataclysm.aspects.ignis;

import net.lostfromsleep.dots.aspects.flaw.FlawDefinition;
import net.lostfromsleep.dots.helpers.BonusHelper;
import net.lostfromsleep.dots.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class AshenFrailtyFlaw extends FlawDefinition {
    public AshenFrailtyFlaw() {
        super("ashen_frailty", "[Ashen Frailty]");
    }

    @Override
    public String getDescription() {
        return "Heat-brittled bones, light as ash - a fall lands harder than it has any right to, worst while you're still burning.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        BonusHelper.addVulnerability(player, BonusRegistry.FALL_VULNERABILITY, player.isOnFire() ? 1.0F : 0.5F);
    }
}
