package net.goatmorreti.aspect_cataclysm.skills.content.ender_guardian;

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

/** Marks the nearest hostile target the way the Ender Guardian marks its prey. */
public final class GuardiansGazeAbility {

    private static final double RANGE = 20.0;

    private GuardiansGazeAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("guardians_gaze", "guardians_gaze", new GuardiansGazeBehavior())
                .cost(40).cooldown(160).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("guardians_gaze", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("guardians_gaze"))
                .layout(990, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class GuardiansGazeBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            LivingEntity target = findTarget(user, serverLevel);
            if (target == null) return;

            target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 200, 0));
            target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 1));

            serverLevel.playSound(null, target.blockPosition(), SoundEvents.ENDERMAN_STARE, SoundSource.PLAYERS, 1.0f, 1.0f);
            serverLevel.sendParticles(ParticleTypes.END_ROD, target.getX(), target.getY(1.0), target.getZ(), 10, 0.2, 0.3, 0.2, 0.01);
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
