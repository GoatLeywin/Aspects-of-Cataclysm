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
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/** A blazing dash that scorches everything caught between where you were and where you land. */
public final class FlareDashAbility {

    private static final double DISTANCE = 9.0;
    private static final float DAMAGE = 6.0F;

    private FlareDashAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("flare_dash", "flare_dash", new FlareDashBehavior())
                .cost(55).cooldown(160).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("flare_dash", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("flare_dash"))
                .layout(980, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class FlareDashBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            Vec3 start = user.position();
            Vec3 forward = user.getLookAngle().multiply(1, 0, 1).normalize();
            Vec3 destination = start.add(forward.scale(DISTANCE));
            DamageSource fire = CMDamageTypes.causeFlameStrikeDamage(user, user);

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class,
                    user.getBoundingBox().expandTowards(destination.subtract(start)).inflate(1.0), e -> e != user && e.isAlive())) {
                target.hurt(fire, DAMAGE);
                target.setSecondsOnFire(4);
            }

            user.teleportTo(destination.x, destination.y, destination.z);
            user.fallDistance = 0;

            serverLevel.playSound(null, destination.x, destination.y, destination.z, SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 1.0f, 1.1f);
            serverLevel.sendParticles(ParticleTypes.FLAME, destination.x, destination.y + 0.5, destination.z, 30, 0.4, 0.5, 0.4, 0.05);
        }
    }
}
