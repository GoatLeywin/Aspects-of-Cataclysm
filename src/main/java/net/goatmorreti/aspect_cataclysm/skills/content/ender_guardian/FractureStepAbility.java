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
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/** A short sideways blink through a fracture in the world, landing braced. */
public final class FractureStepAbility {

    private static final double DISTANCE = 6.0;

    private FractureStepAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("fracture_step", "fracture_step", new FractureStepBehavior())
                .cost(35).cooldown(140).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("fracture_step", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("fracture_step"))
                .layout(1050, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class FractureStepBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            Vec3 start = user.position();
            Vec3 destination = start.add(user.getLookAngle().multiply(1, 0, 1).normalize().scale(DISTANCE));

            user.teleportTo(destination.x, destination.y, destination.z);
            user.fallDistance = 0;
            user.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 60, 0));

            serverLevel.playSound(null, destination.x, destination.y, destination.z, SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.PLAYERS, 1.0f, 1.1f);
            serverLevel.sendParticles(ParticleTypes.REVERSE_PORTAL, destination.x, destination.y + 1, destination.z, 15, 0.3, 0.5, 0.3, 0.02);
        }
    }
}
