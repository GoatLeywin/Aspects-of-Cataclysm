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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/** A pulse of null space shoves everything nearby away from you. */
public final class NullPulseAbility {

    private static final double RADIUS = 5.0;
    private static final double PUSH_STRENGTH = 1.0;

    private NullPulseAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("null_pulse", "null_pulse", new NullPulseBehavior())
                .cost(35).cooldown(140).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("null_pulse", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("null_pulse"))
                .layout(990, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class NullPulseBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            AABB range = user.getBoundingBox().inflate(RADIUS);
            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                Vec3 push = target.position().subtract(user.position()).normalize().scale(PUSH_STRENGTH);
                target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.4, push.z));
                target.hurtMarked = true;
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.SHULKER_TELEPORT, SoundSource.PLAYERS, 1.0f, 1.3f);
            serverLevel.sendParticles(ParticleTypes.REVERSE_PORTAL, user.getX(), user.getY() + 0.5, user.getZ(), 40, RADIUS / 2, 0.4, RADIUS / 2, 0.05);
        }
    }
}
