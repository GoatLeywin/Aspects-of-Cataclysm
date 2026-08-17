package net.goatmorreti.aspect_cataclysm.effects;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class PhantomFormEffect extends MobEffect {
    public PhantomFormEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x66ccff); // Light blue color
    }

    // noPhysics is reset on effect end by PhantomFormEffectListener (registered on
    // NeoForge.EVENT_BUS) - removeAttributeModifiers(AttributeMap) no longer takes the
    // LivingEntity it would need to do that here directly.

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        Vec3 movement = entity.getDeltaMovement();
        double yVel = movement.y;

        // Check the block at the player's feet
        BlockPos feetPos = entity.blockPosition();
        BlockState feetState = entity.level().getBlockState(feetPos);

        if (entity.isShiftKeyDown()) {
            entity.noPhysics = true;
        } else if (yVel < 0 && feetState.isSolid()) {
            movement = new Vec3(movement.x, 0, movement.z);
        }

        if (feetState.isSolid()) {
            entity.noPhysics = true;
//
            if (Minecraft.getInstance().player.input.jumping) {
                movement = new Vec3(movement.x, 1.0, movement.z);
            }
        }

        entity.setDeltaMovement(movement);
        entity.fallDistance = 0;
        return true;
    }

}
