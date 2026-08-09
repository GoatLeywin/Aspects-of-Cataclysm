package net.goatmorreti.aspect_cataclysm.aspects.ignis;

import net.goatmorreti.shadow_slave.aspects.innate.InnateAbilityDefinition;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class CinderHeartInnate extends InnateAbilityDefinition {
    private static final int FLARE_TICKS = 40;

    public CinderHeartInnate() {
        super("cinder_heart", "[Cinder Heart]");
    }

    @Override
    public String getDescription() {
        return "A coal of the hardest fire in the world burns in your chest and never truly goes out - it flares hotter whenever you land a strike.";
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) return;

        BonusHelper.addResistance(player, BonusRegistry.FIRE_RESISTANCE, 0.5F);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity target) {
        if (attacker.level().isClientSide) return;
        attacker.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, FLARE_TICKS, 0));
    }
}
