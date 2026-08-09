package net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.shadow_slave.skills.SkillBehavior;
import net.goatmorreti.shadow_slave.skills.SkillMode;
import net.goatmorreti.shadow_slave.skills.SkillNode;
import net.goatmorreti.shadow_slave.skills.SkillNodeType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;

import java.util.function.Consumer;

/** Frost creeps outward, gripping everything nearby. */
public final class WintersGraspAbility {

    private static final double RADIUS = 6.0;

    private WintersGraspAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("winters_grasp", "winters_grasp", new WintersGraspBehavior())
                .cost(60).cooldown(180).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("winters_grasp", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("winters_grasp"))
                .layout(520, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class WintersGraspBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            AABB range = user.getBoundingBox().inflate(RADIUS);
            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120, 2));
                target.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 120, 1));
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.PLAYER_HURT_FREEZE, SoundSource.PLAYERS, 1.0f, 0.8f);
            serverLevel.sendParticles(ParticleTypes.SNOWFLAKE, user.getX(), user.getY() + 0.5, user.getZ(), 60, RADIUS / 2, 0.5, RADIUS / 2, 0.05);
        }
    }
}
