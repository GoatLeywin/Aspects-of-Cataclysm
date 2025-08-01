package net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.aspect_abilities;

import com.github.L_Ender.cataclysm.entity.InternalAnimationMonster.IABossMonsters.Maledictus.Maledictus_Entity;
import com.github.L_Ender.cataclysm.init.ModEntities;
import net.goatmorreti.aspect_cataclysm.registry.ModEffects;
import net.goatmorreti.shadow_slave.abilities.aspect_abilities.AbstractAspectAbility;
import net.goatmorreti.shadow_slave.capabilities.providers.SoulCoreComponentProvider;
import net.goatmorreti.shadow_slave.enchantments.AbstractEnchantment;
import net.goatmorreti.shadow_slave.handlers.TransformationHandler;
import net.goatmorreti.shadow_slave.helpers.EnchantmentHelper;
import net.goatmorreti.shadow_slave.helpers.TaskSchedulerHelper;
import net.goatmorreti.shadow_slave.network.ShadowSlaveModNetwork;
import net.goatmorreti.shadow_slave.network.packets.S2C.S2CSyncSorceryPacket;
import net.goatmorreti.shadow_slave.registry.EnchantmentRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class SoulKingAbility extends AbstractAspectAbility {
    public SoulKingAbility() {
        super(
                "soul_king",
                500,
                600,
                0.5F,
                List.of()
        );
    }

    @Override
    public boolean canActivate(LivingEntity user) {
        return true;
    }

    @Override
    public void activate(LivingEntity user) {
        if (!(user instanceof ServerPlayer serverPlayer)) return;

        Player player = serverPlayer;
        var current = TransformationHandler.getTransformation(player);
        var target = ModEntities.MALEDICTUS.get();

        if (current == null || !current.getType().equals(target)) {
            drainSoulEssence(user);
            TransformationHandler.transformPlayer(serverPlayer, target);
            TaskSchedulerHelper.scheduleWhile(() ->
                            player.getCapability(SoulCoreComponentProvider.SOUL_CORE)
                                    .map(soul -> soul.getSoulEssence() >= 10)
                                    .orElse(false)
                                    && TransformationHandler.getTransformation(player) != null
                                    && TransformationHandler.getTransformation(player).getType().equals(ModEntities.MALEDICTUS.get()),
                    tick -> player.getCapability(SoulCoreComponentProvider.SOUL_CORE).ifPresent(soul -> {
                        soul.drainSoulEssence(10);
                        if (soul.getSoulEssence() < 10) {
                            TransformationHandler.revertTransformation(serverPlayer);
                        }
                    })
            );
        } else {
            TransformationHandler.revertTransformation(serverPlayer);
        }
    }


    @Override
    public void onInputStart(LivingEntity user) {
        if (canActivate(user) && !isOnCooldown(user) && hasEnoughSoulEssence(user)) {
            activate(user);
            doCooldown(user);
        }
    }

    @Override public void onInputRelease(LivingEntity user, int heldTicks) {}
    @Override public void tick(LivingEntity user) {}
    @Override public void clientTick(LivingEntity user) {}
    @Override public void onStart(LivingEntity user) {}
    @Override public void onEnd(LivingEntity user) {}
    @Override public void onInputCancel(LivingEntity user) {}
}
