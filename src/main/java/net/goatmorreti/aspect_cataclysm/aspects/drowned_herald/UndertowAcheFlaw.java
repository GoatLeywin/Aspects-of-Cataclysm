package net.goatmorreti.aspect_cataclysm.aspects.drowned_herald;

import net.goatmorreti.shadow_slave.aspects.flaw.FlawDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

public class UndertowAcheFlaw extends FlawDefinition {
    public UndertowAcheFlaw() {
        super("undertow_ache", "[Undertow Ache]");
    }

    @Override
    public String getDescription() {
        return "Legs that remember being pulled under - solid ground never quite agrees with you, and moving fast on it pulls them off-balance.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        BonusHelper.addVulnerability(player, BonusRegistry.FALL_VULNERABILITY, player.isSprinting() ? 0.85F : 0.5F);
    }
}
