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
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/** A short dash that leaves a trail of embers - and anything standing in it catches fire. */
public final class CinderStepAbility {

    private static final double DISTANCE = 6.0;

    private CinderStepAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("cinder_step", "cinder_step", new CinderStepBehavior())
                .cost(35).cooldown(120).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("cinder_step", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("cinder_step"))
                .layout(860, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class CinderStepBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            Vec3 start = user.position();
            Vec3 destination = start.add(user.getLookAngle().multiply(1, 0, 1).normalize().scale(DISTANCE));

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, user.getBoundingBox().expandTowards(destination.subtract(start)).inflate(1.0),
                    e -> e != user && e.isAlive())) {
                target.setSecondsOnFire(3);
            }

            user.teleportTo(destination.x, destination.y, destination.z);
            user.fallDistance = 0;

            serverLevel.playSound(null, destination.x, destination.y, destination.z, SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 1.0f, 1.2f);
            serverLevel.sendParticles(ParticleTypes.FLAME, destination.x, destination.y + 0.5, destination.z, 20, 0.3, 0.5, 0.3, 0.02);
        }
    }
}
