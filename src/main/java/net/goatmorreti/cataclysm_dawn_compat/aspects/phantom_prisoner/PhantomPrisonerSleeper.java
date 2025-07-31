package net.goatmorreti.cataclysm_dawn_compat.aspects.phantom_prisoner;

import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank;
import net.goatmorreti.shadow_slave.registry.AttributeRegistry;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class PhantomPrisonerSleeper extends AbstractAspectRank {
    public PhantomPrisonerSleeper() {
        super(
                "Phantom Prisoner", // Aspect Name
                AspectRank.DIVINE, // Aspect Rank
                SoulRank.Sleeper, // Soul Rank
                "[Ice Cold]", // Flaw Name
                "[Son of Snow]", //Innate Ability Name
                List.of(AttributeRegistry.MARK_OF_DIVINITY), // Attributes
                100.0, // Max Soul Essence
                1.0, // Soul Regen
                "phantom_prisoner:sleeper", // Aspect Rank ID
                List.of(
                        new AbilityRequirement("phantom_blades", 0.0),
                        new AbilityRequirement("soul_wave", 0.0)
                ) // Abilities with unlock conditions
        );
    }

    @Override
    public void tick(Player player) {
        this.applyInnateAbilityEffect(player);
        this.applyFlawEffect(player);
    }

    @Override
    public void applyFlawEffect(Player player) {

    }

    @Override
    public void applyInnateAbilityEffect(Player player) {
        if (player.level().isClientSide) return; // Server-side only

    }
}

