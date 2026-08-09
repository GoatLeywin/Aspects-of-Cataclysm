package net.goatmorreti.aspect_cataclysm.skills.content.ignis;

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
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/**
 * A cone of Ignis's own flame damage (CMDamageTypes.FLAME_STRIKE) in front of the caster - the
 * same damage type the boss's fire attacks use.
 */
public final class InfernalBarrageAbility {

    private static final double RANGE = 8.0;
    private static final float DAMAGE = 6.0F;
    private static final int FIRE_SECONDS = 5;

    private InfernalBarrageAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("infernal_barrage", "infernal_barrage", new InfernalBarrageBehavior())
                .cost(60).cooldown(80).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("infernal_barrage", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("infernal_barrage"))
                .layout(800, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class InfernalBarrageBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            Vec3 look = user.getLookAngle();
            Vec3 origin = user.getEyePosition();
            DamageSource fire = CMDamageTypes.causeFlameStrikeDamage(user, user);

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 1.0f, 0.9f);

            AABB range = user.getBoundingBox().inflate(RANGE);
            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                Vec3 toTarget = target.position().subtract(origin).normalize();
                if (look.dot(toTarget) < 0.7) continue; // roughly a 45-degree cone
                if (!user.hasLineOfSight(target)) continue;

                target.hurt(fire, DAMAGE);
                target.setSecondsOnFire(FIRE_SECONDS);
            }

            for (int i = 0; i < 3; i++) {
                Vec3 point = origin.add(look.scale(i * 2.0 + 1.0));
                serverLevel.sendParticles(ParticleTypes.FLAME, point.x, point.y, point.z, 12, 0.6, 0.4, 0.6, 0.02);
                serverLevel.sendParticles(ParticleTypes.LAVA, point.x, point.y, point.z, 3, 0.4, 0.2, 0.4, 0.0);
            }
        }
    }
}
