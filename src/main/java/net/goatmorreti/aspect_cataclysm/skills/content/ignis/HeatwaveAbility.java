package net.goatmorreti.aspect_cataclysm.skills.content.ignis;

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
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/** A wall of heat rolls outward from you, shoving and igniting anything in front of you. */
public final class HeatwaveAbility {

    private static final double RANGE = 7.0;
    private static final double PUSH_STRENGTH = 1.2;

    private HeatwaveAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("heatwave", "heatwave", new HeatwaveBehavior())
                .cost(50).cooldown(160).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("heatwave", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("heatwave"))
                .layout(920, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class HeatwaveBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            Vec3 look = user.getLookAngle();
            Vec3 origin = user.getEyePosition();

            AABB range = user.getBoundingBox().inflate(RANGE);
            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                Vec3 toTarget = target.position().subtract(origin).normalize();
                if (look.dot(toTarget) < 0.6) continue;

                target.setSecondsOnFire(4);
                Vec3 push = toTarget.scale(PUSH_STRENGTH);
                target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.3, push.z));
                target.hurtMarked = true;
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.FIRE_AMBIENT, SoundSource.PLAYERS, 1.2f, 0.7f);
            serverLevel.sendParticles(ParticleTypes.FLAME, origin.x, origin.y, origin.z, 40, 1.0, 0.5, 1.0, 0.1);
        }
    }
}
