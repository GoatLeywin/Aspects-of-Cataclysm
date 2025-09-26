package net.goatmorreti.aspect_cataclysm.abilities.drowned_herald.aspect_abilities;

import com.github.L_Ender.cataclysm.init.ModEntities;
import net.goatmorreti.shadow_slave.abilities.aspect_abilities.AbstractAspectAbility;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;

import java.util.List;

public class CallTheDeepAbility extends AbstractAspectAbility {
    private static final List<EntityType<? extends Mob>> POSSIBLE_SUMMONS = List.of(
            ModEntities.DEEPLING.get(),
            ModEntities.DEEPLING_ANGLER.get(),
            ModEntities.DEEPLING_BRUTE.get(),
            ModEntities.DEEPLING_PRIEST.get(),
            ModEntities.DEEPLING_WARLOCK.get()
    );

    public CallTheDeepAbility() {
        super(
                "call_the_deep",
                50,  // soul essence cost
                60,  // cooldown
                1,   // minimum rank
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

        // Spawn between 1 and 3 helpers
        int count = 3 + random.nextInt(3);

        for (int i = 0; i < count; i++) {
            // Pick a random entity type
            EntityType<? extends Mob> summonType = POSSIBLE_SUMMONS.get(random.nextInt(POSSIBLE_SUMMONS.size()));

            Mob summoned = summonType.create(serverLevel);
            if (summoned == null) continue;

            // Spawn near the player
            double offsetX = (random.nextDouble() - 0.5) * 4.0;
            double offsetZ = (random.nextDouble() - 0.5) * 4.0;
            summoned.moveTo(
                    user.getX() + offsetX,
                    user.getY(),
                    user.getZ() + offsetZ,
                    user.getYRot(),
                    0.0F
            );

            // === FRIENDLY BEHAVIOR ===
            // 1. Follow summoner
            summoned.goalSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.FollowOwnerGoal(
                    (net.minecraft.world.entity.TamableAnimal) summoned, // only works if summon is Tamable
                    1.2D,
                    6.0F,
                    2.0F,
                    false
            ));

            // 2. Attack enemies that hurt the summoner
            summoned.targetSelector.addGoal(2, new net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal(summoned));

            // 3. Attack what the summoner attacks
            summoned.targetSelector.addGoal(3, new net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal(
                    (net.minecraft.world.entity.TamableAnimal) summoned
            ));
            summoned.targetSelector.addGoal(4, new net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal(
                    (net.minecraft.world.entity.TamableAnimal) summoned
            ));

            serverLevel.addFreshEntity(summoned);
        }
    }

    @Override public void onInputRelease(LivingEntity user, int heldTicks) {}
    @Override public void tick(LivingEntity user) {}
    @Override public void clientTick(LivingEntity user) {}
    @Override public void onStart(LivingEntity user) {}
    @Override public void onEnd(LivingEntity user) {}
    @Override public void onInputCancel(LivingEntity user) {}
}
