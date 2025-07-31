package net.goatmorreti.cataclysm_dawn_compat.abilities.maledictus;

import com.github.L_Ender.cataclysm.config.CMConfig;
import com.github.L_Ender.cataclysm.entity.projectile.Phantom_Halberd_Entity;
import com.github.L_Ender.cataclysm.init.ModParticle;
import net.goatmorreti.shadow_slave.abilities.AbstractAspectAbility;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PhantomBladesAbility extends AbstractAspectAbility {
    public PhantomBladesAbility() {
        super(
                "phantom_blades",
                50,
                100
        );
    }

    @Override
    public boolean canActivate(LivingEntity user) {
        return true;
    }

    @Override
    public void activate(LivingEntity user) {
        Level level = user.level();
        if (!level.isClientSide) {
            StrikeWindmillHalberd(level, user, 7, 5, 1.0, 1.0, 0.2, 1);
        }
    }

    @Override
    public void tick(LivingEntity livingEntity) {

    }

    @Override
    public void clientTick(LivingEntity livingEntity) {

    }

    @Override
    public void onStart(LivingEntity livingEntity) {

    }

    @Override
    public void onEnd(LivingEntity livingEntity) {

    }

    @Override
    public void onInputStart(LivingEntity user) {
        if (canActivate(user) && !isOnCooldown(user)) {
            activate(user);
            doCooldown(user);
        }
    }

    @Override
    public void onInputRelease(LivingEntity livingEntity, int i) {

    }

    @Override
    public void onInputCancel(LivingEntity livingEntity) {

    }

    // Copied and adapted from Soul_Render
    private void StrikeWindmillHalberd(Level level, LivingEntity player, int numberOfBranches, int particlesPerBranch, double initialRadius, double radiusIncrement, double curveFactor, int delay) {
        float angleIncrement = (float)((Math.PI * 2D) / (double)numberOfBranches);

        for (int branch = 0; branch < numberOfBranches; ++branch) {
            float baseAngle = angleIncrement * (float)branch;

            for (int i = 0; i < particlesPerBranch; ++i) {
                double currentRadius = initialRadius + (double)i * radiusIncrement;
                float currentAngle = (float)((double)baseAngle + (double)((float)i * angleIncrement) / initialRadius + (double)((float)((double)i * curveFactor)));
                double xOffset = currentRadius * Math.cos(currentAngle);
                double zOffset = currentRadius * Math.sin(currentAngle);
                double spawnX = player.getX() + xOffset;
                double spawnY = player.getY() + 0.3;
                double spawnZ = player.getZ() + zOffset;
                int d3 = delay * (i + 1);
                double deltaX = level.getRandom().nextGaussian() * 0.007;
                double deltaY = level.getRandom().nextGaussian() * 0.007;
                double deltaZ = level.getRandom().nextGaussian() * 0.007;

                if (level.isClientSide) {
                    level.addParticle((ParticleOptions) ModParticle.PHANTOM_WING_FLAME.get(), spawnX, spawnY, spawnZ, deltaX, deltaY, deltaZ);
                }

                spawnHalberd(spawnX, spawnZ, player.getY() - 5.0F, player.getY() + 3.0F, currentAngle, d3, level, player);
            }
        }
    }

    private void spawnHalberd(double x, double z, double minY, double maxY, float rotation, int delay, Level world, LivingEntity player) {
        BlockPos blockpos = BlockPos.containing(x, maxY, z);
        boolean flag = false;
        double d0 = 0.0;

        do {
            BlockPos blockpos1 = blockpos.below();
            BlockState blockstate = world.getBlockState(blockpos1);
            if (blockstate.isFaceSturdy(world, blockpos1, Direction.UP)) {
                if (!world.isEmptyBlock(blockpos)) {
                    BlockState blockstate1 = world.getBlockState(blockpos);
                    VoxelShape voxelshape = blockstate1.getCollisionShape(world, blockpos);
                    if (!voxelshape.isEmpty()) {
                        d0 = voxelshape.max(Axis.Y);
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
                    rotation, delay, player,
                    (float) CMConfig.PhantomHalberddamage
            ));
        }
    }
}
