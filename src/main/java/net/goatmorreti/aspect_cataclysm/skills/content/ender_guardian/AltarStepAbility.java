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
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/** A short blink through the void, like stepping through the Altar of Void itself. */
public final class AltarStepAbility {

    private static final double DISTANCE = 10.0;

    private AltarStepAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("altar_step", "altar_step", new AltarStepBehavior())
                .cost(40).cooldown(60).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("altar_step", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("altar_step"))
                .layout(930, 150)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class AltarStepBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            Vec3 start = user.position();
            Vec3 destination = start.add(user.getLookAngle().scale(DISTANCE));

            serverLevel.sendParticles(ParticleTypes.REVERSE_PORTAL, start.x, start.y + 1, start.z, 20, 0.3, 0.5, 0.3, 0.02);

            user.teleportTo(destination.x, destination.y, destination.z);
            user.fallDistance = 0;

            serverLevel.playSound(null, destination.x, destination.y, destination.z, SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0f, 1.0f);
            serverLevel.sendParticles(ParticleTypes.REVERSE_PORTAL, destination.x, destination.y + 1, destination.z, 20, 0.3, 0.5, 0.3, 0.02);
        }
    }
}
