package net.goatmorreti.aspect_cataclysm.abilities.drowned_herald.aspect_abilities;

import com.github.L_Ender.cataclysm.init.ModEntities;
import com.github.L_Ender.cataclysm.init.ModItems;
import net.goatmorreti.aspect_cataclysm.capabilities.providers.AspectCataclysmComponentProvider;
import net.goatmorreti.shadow_slave.abilities.aspect_abilities.AbstractAspectAbility;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class CallTheDeepAbility extends AbstractAspectAbility {
    private static final List<EntityType<? extends Mob>> POSSIBLE_SUMMONS = List.of(
            ModEntities.DEEPLING.get(),
            ModEntities.DEEPLING_BRUTE.get(),
            ModEntities.DEEPLING_PRIEST.get(),
            ModEntities.DEEPLING_WARLOCK.get()
    );

    public CallTheDeepAbility() {
        super(
                "call_the_deep",
                50,
                60,
                1,
                List.of()
        );
    }

    @Override
    public boolean canActivate(LivingEntity user) {
        return user.level() instanceof ServerLevel;
    }

    @Override
    public void activate(LivingEntity user) {
        if (!(user.level() instanceof ServerLevel serverLevel)) return;

        RandomSource random = serverLevel.getRandom();
        int count = 3 + random.nextInt(3);

        for (int i = 0; i < count; i++) {
            EntityType<? extends Mob> summonType = POSSIBLE_SUMMONS.get(random.nextInt(POSSIBLE_SUMMONS.size()));
            Mob summoned = summonType.create(serverLevel);
            if (summoned == null) continue;

            double offsetX = (random.nextDouble() - 0.5) * 4.0;
            double offsetZ = (random.nextDouble() - 0.5) * 4.0;
            summoned.moveTo(user.getX() + offsetX, user.getY(), user.getZ() + offsetZ, user.getYRot(), 0.0F);

            if (summoned.getType() == ModEntities.DEEPLING.get()) {
                summoned.setItemInHand(InteractionHand.MAIN_HAND, ModItems.CORAL_SPEAR.get().getDefaultInstance());
            } else if (summoned.getType() == ModEntities.DEEPLING_BRUTE.get()) {
                summoned.setItemInHand(InteractionHand.MAIN_HAND, ModItems.CORAL_BARDICHE.get().getDefaultInstance());
            } else if (summoned.getType() == ModEntities.DEEPLING_PRIEST.get() || summoned.getType() == ModEntities.DEEPLING_WARLOCK.get()) {
                summoned.setItemInHand(InteractionHand.MAIN_HAND, ModItems.ATHAME.get().getDefaultInstance());
            }

            // === Spawn Wolf Rider ===
            Wolf wolf = EntityType.WOLF.create(serverLevel);
            if (wolf != null) {
                wolf.moveTo(summoned.getX(), summoned.getY(), summoned.getZ(), summoned.getYRot(), 0.0F);

                if (user instanceof Player player) {
                    wolf.tame(player);
                    wolf.setOwnerUUID(player.getUUID());
                }

                serverLevel.addFreshEntity(wolf);
                wolf.startRiding(summoned, true);
                wolf.setInvulnerable(true);
                wolf.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, Integer.MAX_VALUE, 0, false, false));
                wolf.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, Integer.MAX_VALUE, 0, false, false));
                wolf.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, Integer.MAX_VALUE, 0, false, false));
            }
            serverLevel.addFreshEntity(summoned);

            if (user instanceof Player player) {
                player.getCapability(AspectCataclysmComponentProvider.ASPECT_CATACLYSM).ifPresent(cap -> {
                    cap.addSummon(summoned.getUUID(), wolf.getUUID());
                });
            }
        }
    }

    @Override public void onInputRelease(LivingEntity user, int heldTicks) {}
    @Override public void tick(LivingEntity user) {}
    @Override public void clientTick(LivingEntity user) {}
    @Override public void onStart(LivingEntity user) {}
    @Override public void onEnd(LivingEntity user) {}
    @Override public void onInputCancel(LivingEntity user) {}
}
