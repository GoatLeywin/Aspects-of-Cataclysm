package net.goatmorreti.aspect_cataclysm.skills.content.ender_guardian;

import com.github.L_Ender.cataclysm.util.CMDamageTypes;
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
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/**
 * A far stronger shot than Void Beam - carries real Cataclysm DEATHLASER damage rather than plain
 * LASER, the same escalation the Ender Guardian's own attacks make at higher intensity.
 */
public final class CataclysmicBeamAbility {

    private static final double RANGE = 28.0;
    private static final float DAMAGE = 14.0F;

    private CataclysmicBeamAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("cataclysmic_beam", "cataclysmic_beam", new CataclysmicBeamBehavior())
                .cost(90).cooldown(260).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("cataclysmic_beam", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("cataclysmic_beam"))
                .layout(930, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class CataclysmicBeamBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            LivingEntity target = findTarget(user, serverLevel);
            if (target == null) return;

            DamageSource deathLaser = CMDamageTypes.causeDeathLaserDamage(user, user);
            target.hurt(deathLaser, DAMAGE);

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.ENDER_DRAGON_SHOOT, SoundSource.PLAYERS, 1.0f, 0.9f);
            drawBeam(serverLevel, user.getEyePosition(), target.position().add(0, target.getBbHeight() / 2, 0));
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

        private void drawBeam(ServerLevel level, Vec3 from, Vec3 to) {
            Vec3 delta = to.subtract(from);
            int steps = Math.max(1, (int) (delta.length() * 3));
            for (int i = 0; i <= steps; i++) {
                Vec3 point = from.add(delta.scale((double) i / steps));
                level.sendParticles(ParticleTypes.END_ROD, point.x, point.y, point.z, 2, 0.02, 0.02, 0.02, 0.0);
            }
        }
    }
}
