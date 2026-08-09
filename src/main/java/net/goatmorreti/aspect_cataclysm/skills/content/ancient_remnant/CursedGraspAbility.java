package net.goatmorreti.aspect_cataclysm.skills.content.ancient_remnant;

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
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

/** Marks a target with the same curse that's kept the pyramid's guardians standing long past their time. */
public final class CursedGraspAbility {

    private static final double RANGE = 16.0;

    private CursedGraspAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("cursed_grasp", "cursed_grasp", new CursedGraspBehavior())
                .cost(45).cooldown(160).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("cursed_grasp", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("cursed_grasp"))
                .layout(1190, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class CursedGraspBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            LivingEntity target = findTarget(user, serverLevel);
            if (target == null) return;

            target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 160, 1));
            target.addEffect(new MobEffectInstance(MobEffects.UNLUCK, 160, 0));

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.EVOKER_CAST_SPELL, SoundSource.PLAYERS, 1.0f, 0.8f);
            serverLevel.sendParticles(ParticleTypes.SOUL, target.getX(), target.getY(1.0), target.getZ(), 15, 0.3, 0.4, 0.3, 0.02);
        }

        private LivingEntity findTarget(LivingEntity caster, Level level) {
            LivingEntity closest = null;
            double closestDist = Double.MAX_VALUE;

            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, caster.getBoundingBox().inflate(RANGE))) {
                if (e == caster) continue;
                if (caster.isAlliedTo(e)) continue;
                if (!(e instanceof Mob)) continue;
                if (!caster.hasLineOfSight(e)) continue;

                double dist = caster.distanceToSqr(e);
                if (dist < closestDist) {
                    closest = e;
                    closestDist = dist;
                }
            }

            return closest;
        }
    }
}
