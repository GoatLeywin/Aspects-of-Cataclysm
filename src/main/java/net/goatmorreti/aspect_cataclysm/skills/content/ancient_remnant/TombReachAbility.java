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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/** A grip that reaches out and drags the nearest hostile target straight to you. */
public final class TombReachAbility {

    private static final double RANGE = 12.0;
    private static final double PULL_STRENGTH = 1.2;

    private TombReachAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("tomb_reach", "tomb_reach", new TombReachBehavior())
                .cost(45).cooldown(160).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("tomb_reach", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("tomb_reach"))
                .layout(1250, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class TombReachBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            LivingEntity target = findTarget(user, serverLevel);
            if (target == null) return;

            Vec3 pull = user.position().subtract(target.position()).normalize().scale(PULL_STRENGTH);
            target.setDeltaMovement(target.getDeltaMovement().add(pull.x, 0.3, pull.z));
            target.hurtMarked = true;

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.HUSK_AMBIENT, SoundSource.PLAYERS, 1.0f, 0.8f);
            serverLevel.sendParticles(ParticleTypes.CRIT, target.getX(), target.getY(1.0), target.getZ(), 10, 0.2, 0.3, 0.2, 0.05);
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
