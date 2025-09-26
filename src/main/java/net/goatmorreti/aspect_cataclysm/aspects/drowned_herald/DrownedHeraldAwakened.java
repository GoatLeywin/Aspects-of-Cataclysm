package net.goatmorreti.aspect_cataclysm.aspects.drowned_herald;

import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.AttributeRegistry;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class DrownedHeraldAwakened extends AbstractAspectRank {
    public DrownedHeraldAwakened() {
        super(
                "Drowned Herald", // Aspect Name
                AspectRank.ASCENDED, // Aspect Rank
                SoulRank.Sleeper, // Soul Rank
                "[Ocean's Curse]", // Flaw Name
                "[Leviathan's Blessing]", //Innate Ability Name
                List.of(AttributeRegistry.BATTLE_MASTER), // Attributes
                100.0, // Max Soul Essence
                1.0, // Soul Regen
                "drowned_herald:sleeper", // Aspect Rank ID
                List.of(
                        "tidal_tentacle"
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
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.BLAST_VULNERABILITY, 0.5F);
        BonusHelper.addVulnerability(player, AspectCataclysmRegistry.SOUND_VULNERABILITY, 2.0F);
    }

    @Override
    public void applyInnateAbilityEffect(Player player) {
        BonusHelper.addResistance(player, BonusRegistry.CORRUPTION_RESISTANCE, 0.5F);
    }
}

