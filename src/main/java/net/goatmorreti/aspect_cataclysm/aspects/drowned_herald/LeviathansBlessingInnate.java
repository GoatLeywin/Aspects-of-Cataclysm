package net.goatmorreti.aspect_cataclysm.aspects.drowned_herald;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class LeviathansBlessingInnate extends InnateAbilityDefinition {
    private static final float TRIBUTE_CHANCE = 0.15F;

    private final Random random = new Random();

    public LeviathansBlessingInnate() {
        super("leviathans_blessing", "[Leviathan's Blessing]");
    }

    @Override
    public String getDescription() {
        return "Something older than the ocean floor answered your tribute - corruption slides off you like water, and landing a blow can call it to answer for you.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        BonusHelper.addResistance(player, BonusRegistry.CORRUPTION_RESISTANCE, 0.5F);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity target) {
        if (attacker.level().isClientSide) return;
        if (random.nextFloat() >= TRIBUTE_CHANCE) return;

        List<MobEffectInstance> negativeEffects = attacker.getActiveEffects().stream()
                .filter(effect -> effect.getEffect().getCategory() == MobEffectCategory.HARMFUL)
                .collect(Collectors.toList());
        if (negativeEffects.isEmpty()) return;

        MobEffectInstance toRemove = negativeEffects.get(random.nextInt(negativeEffects.size()));
        attacker.removeEffect(toRemove.getEffect());
    }
}
