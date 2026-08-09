package net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner;

import com.github.L_Ender.cataclysm.entity.projectile.Phantom_Arrow_Entity;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank.SoulRank;
import net.goatmorreti.shadow_slave.capabilities.components.AspectComponent;
import net.goatmorreti.shadow_slave.capabilities.providers.AspectComponentProvider;
import net.goatmorreti.shadow_slave.skills.SkillBehavior;
import net.goatmorreti.shadow_slave.skills.SkillMode;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/** A mode on the "phantom_control" node (see PhantomControlAbility), not its own node. */
public final class PhantomBarrageTechnique {

    private static final int BASE_ARROW_COUNT = 3;
    private static final int MAX_ARROW_COUNT = 10;

    private PhantomBarrageTechnique() {
    }

    public static SkillMode buildMode() {
        return SkillMode.builder("phantom_barrage", "phantom_control", new PhantomBarrageBehavior())
                .cost(80).cooldown(120).masteryGain(1f)
                .build();
    }

    private static final class PhantomBarrageBehavior implements SkillBehavior {
        @Override
        public boolean canActivate(LivingEntity user) {
            return user instanceof Player;
        }

        @Override
        public void activate(LivingEntity user) {
            if (!(user instanceof Player player)) return;

            AspectComponent aspectComponent = player.getCapability(AspectComponentProvider.ASPECT).orElse(null);
            if (aspectComponent == null || aspectComponent.getAspectRank() == null) return;

            SoulRank rank = aspectComponent.getAspectRank().getSoulRank();

            int arrowCount = BASE_ARROW_COUNT + rank.ordinal();
            arrowCount = Math.min(arrowCount, MAX_ARROW_COUNT);

            Level world = user.level();

            if (world instanceof ServerLevel serverLevel) {
                serverLevel.playSound(null, user.blockPosition(), SoundEvents.PHANTOM_FLAP, SoundSource.PLAYERS, 1.0f, 1.1f);
            }

            float spreadAngle = 15.0f;
            float halfSpread = spreadAngle * (arrowCount - 1) / 2f;

            for (int i = 0; i < arrowCount; i++) {
                Phantom_Arrow_Entity arrow = new Phantom_Arrow_Entity(world, user);
                arrow.setOwner(user);

                float angleOffset = -halfSpread + spreadAngle * i;

                float yaw = user.getYRot() + angleOffset;
                float pitch = user.getXRot();

                double radYaw = Math.toRadians(-yaw);
                double radPitch = Math.toRadians(-pitch);
                double xDir = Math.sin(radYaw) * Math.cos(radPitch);
                double yDir = Math.sin(radPitch);
                double zDir = Math.cos(radYaw) * Math.cos(radPitch);

                double speed = 2.5;
                arrow.setDeltaMovement(xDir * speed, yDir * speed, zDir * speed);
                arrow.setPos(user.getX(), user.getEyeY() - 0.1, user.getZ());

                if (world instanceof ServerLevel serverLevel) {
                    serverLevel.addFreshEntity(arrow);
                    serverLevel.sendParticles(ParticleTypes.SOUL, arrow.getX(), arrow.getY(), arrow.getZ(), 4, 0.05, 0.05, 0.05, 0.0);
                }
            }
        }
    }
}
