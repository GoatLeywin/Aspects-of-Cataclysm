package net.goatmorreti.aspect_cataclysm.skills.content.netherite_monstrosity;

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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/** A lumbering charge forward, carrying real Cataclysm SHREDDER damage - anything in the way gets flattened. */
public final class WreckingChargeAbility {

    private static final double DISTANCE = 7.0;
    private static final float DAMAGE = 7.0F;
    private static final double KNOCKBACK = 1.0;

    private WreckingChargeAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("wrecking_charge", "wrecking_charge", new WreckingChargeBehavior())
                .cost(50).cooldown(180).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("wrecking_charge", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("wrecking_charge"))
                .layout(1120, 150)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class WreckingChargeBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            Vec3 start = user.position();
            Vec3 forward = user.getLookAngle().multiply(1, 0, 1).normalize();
            Vec3 destination = start.add(forward.scale(DISTANCE));

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.ZOMBIFIED_PIGLIN_ANGRY, SoundSource.PLAYERS, 1.0f, 0.7f);

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class,
                    user.getBoundingBox().expandTowards(destination.subtract(start)).inflate(1.0), e -> e != user && e.isAlive())) {
                target.hurt(CMDamageTypes.causeShredderDamage(user), DAMAGE);
                Vec3 push = forward.scale(KNOCKBACK);
                target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.4, push.z));
                target.hurtMarked = true;
            }

            user.teleportTo(destination.x, destination.y, destination.z);
            user.fallDistance = 0;

            serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, destination.x, destination.y, destination.z, 25, 0.5, 0.2, 0.5, 0.02);
        }
    }
}
