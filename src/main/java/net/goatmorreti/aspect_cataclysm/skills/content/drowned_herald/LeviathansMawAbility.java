package net.goatmorreti.aspect_cataclysm.skills.content.drowned_herald;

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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

/** A single, heavy bite - something the size of the Leviathan doesn't need a second one. */
public final class LeviathansMawAbility {

    private static final double RANGE = 6.0;
    private static final float DAMAGE = 12.0F;

    private LeviathansMawAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("leviathans_maw", "leviathans_maw", new LeviathansMawBehavior())
                .cost(60).cooldown(200).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("leviathans_maw", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("leviathans_maw"))
                .layout(710, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class LeviathansMawBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            LivingEntity target = findTarget(user, serverLevel);
            if (target == null) return;

            target.hurt(serverLevel.damageSources().mobAttack(user), DAMAGE);
            serverLevel.playSound(null, target.blockPosition(), SoundEvents.GUARDIAN_ATTACK, SoundSource.PLAYERS, 1.2f, 0.7f);
            serverLevel.sendParticles(ParticleTypes.SPLASH, target.getX(), target.getY(1.0), target.getZ(), 25, 0.4, 0.4, 0.4, 0.1);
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
