package net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner;

import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.AttributeRegistry;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class PhantomPrisonerMaster extends AbstractAspectRank {
    public PhantomPrisonerMaster() {
        super(
                "Phantom Prisoner", // Aspect Name
                AspectRank.DIVINE, // Aspect Rank
                SoulRank.Master, // Soul Rank
                "[Ice Cold]", // Flaw Name
                "[Son of Snow]", //Innate Ability Name
                List.of(AttributeRegistry.MARK_OF_DIVINITY), // Attributes
                1000.0, // Max Soul Essence
                5.0, // Soul Regen
                "phantom_prisoner:master", // Aspect Rank ID
                List.of(
                        "phantom_control"
                ) // Abilities
        );
    }

    @Override
    public void tick(Player player) {
        this.applyInnateAbilityEffect(player);
        this.applyFlawEffect(player);
    }

    @Override
    public void applyFlawEffect(Player player) {
        BonusHelper.addVulnerability(player, BonusRegistry.FIRE_VULNERABILITY, 0.5F);
    }

    @Override
    public void applyInnateAbilityEffect(Player player) {
        if (player.level().isClientSide) return; // Server-side only
        BonusHelper.addResistance(player, BonusRegistry.SOUL_RESISTANCE, 0.5F);
    }
}

