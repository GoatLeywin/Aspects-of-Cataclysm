package net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner;

import com.github.L_Ender.cataclysm.config.CMConfig;
import com.github.L_Ender.cataclysm.entity.projectile.Phantom_Halberd_Entity;
import com.github.L_Ender.cataclysm.init.ModParticle;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank.SoulRank;
import net.goatmorreti.shadow_slave.capabilities.components.AspectComponent;
import net.goatmorreti.shadow_slave.capabilities.providers.AspectComponentProvider;
import net.goatmorreti.shadow_slave.skills.SkillBehavior;
import net.goatmorreti.shadow_slave.skills.SkillMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A mode on the "phantom_control" node (see PhantomControlAbility), not its own node. */
public final class PhantomBladesTechnique {

    private PhantomBladesTechnique() {
    }

    public static SkillMode buildMode() {
        return SkillMode.builder("phantom_blades", "phantom_control", new PhantomBladesBehavior())
                .cost(50).cooldown(100).masteryGain(1f)
                .build();
    }

    private static final class PhantomBladesBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            Level level = user.level();
            if (level.isClientSide) return;

            SoulRank rank = SoulRank.Master;

            if (user instanceof Player player) {
                AspectComponent aspectComponent = player.getCapability(AspectComponentProvider.ASPECT).orElse(null);
                if (aspectComponent != null && aspectComponent.getAspectRank() != null) {
                    rank = aspectComponent.getAspectRank().getSoulRank();
                }
            }

            int masterOrdinal = SoulRank.Master.ordinal();
            int delta = rank.ordinal() - masterOrdinal;

            double radiusScale = Math.pow(2, delta);
            double damageScale = Math.pow(2, delta);

            double initialRadius = 1.0 * radiusScale;
            float halberdDamage = (float) (CMConfig.PhantomHalberddamage * damageScale);

            if (level instanceof ServerLevel serverLevel) {
                serverLevel.playSound(null, user.blockPosition(), SoundEvents.EVOKER_CAST_SPELL, SoundSource.PLAYERS, 1.0f, 1.0f);
            }

            strikeWindmillHalberd(level, user, 7, 5, initialRadius, 1.0, 0.2, 1, halberdDamage);
        }

        private void strikeWindmillHalberd(Level level, LivingEntity player, int numberOfBranches, int particlesPerBranch,
                                            double initialRadius, double radiusIncrement, double curveFactor, int delay, float damage) {

            float angleIncrement = (float) ((Math.PI * 2D) / (double) numberOfBranches);

            for (int branch = 0; branch < numberOfBranches; ++branch) {
                float baseAngle = angleIncrement * branch;

                for (int i = 0; i < particlesPerBranch; ++i) {
                    double currentRadius = initialRadius + i * radiusIncrement;
                    float currentAngle = (float) (baseAngle + (i * angleIncrement) / initialRadius + (i * curveFactor));
                    double xOffset = currentRadius * Math.cos(currentAngle);
                    double zOffset = currentRadius * Math.sin(currentAngle);
                    double spawnX = player.getX() + xOffset;
                    double spawnY = player.getY() + 0.3;
                    double spawnZ = player.getZ() + zOffset;
                    int d3 = delay * (i + 1);

                    if (level.isClientSide) {
                        double dx = level.getRandom().nextGaussian() * 0.007;
                        double dy = level.getRandom().nextGaussian() * 0.007;
                        double dz = level.getRandom().nextGaussian() * 0.007;
                        level.addParticle((ParticleOptions) ModParticle.PHANTOM_WING_FLAME.get(), spawnX, spawnY, spawnZ, dx, dy, dz);
                    }

                    spawnHalberd(spawnX, spawnZ, player.getY() - 5.0F, player.getY() + 3.0F, currentAngle, d3, level, player, damage);
                }
            }
        }

        private void spawnHalberd(double x, double z, double minY, double maxY, float rotation,
                                   int delay, Level world, LivingEntity player, float damage) {
            BlockPos blockpos = BlockPos.containing(x, maxY, z);
            boolean flag = false;
            double d0 = 0.0;

            do {
                BlockPos below = blockpos.below();
                BlockState state = world.getBlockState(below);
                if (state.isFaceSturdy(world, below, Direction.UP)) {
                    if (!world.isEmptyBlock(blockpos)) {
                        VoxelShape shape = world.getBlockState(blockpos).getCollisionShape(world, blockpos);
                        if (!shape.isEmpty()) {
                            d0 = shape.max(Axis.Y);
                        }
                    }
                    flag = true;
                    break;
                }
                blockpos = blockpos.below();
            } while (blockpos.getY() >= Mth.floor(minY) - 1);

            if (flag) {
                world.addFreshEntity(new Phantom_Halberd_Entity(
                        world, x, blockpos.getY() + d0, z,
                        rotation, delay, player, damage
                ));
            }
        }
    }
}
