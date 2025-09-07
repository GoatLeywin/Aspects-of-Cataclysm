package net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.techniques;

import com.github.L_Ender.cataclysm.entity.projectile.Phantom_Arrow_Entity;
import net.goatmorreti.shadow_slave.abilities.aspect_abilities.AbstractAspectAbility;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank.SoulRank;
import net.goatmorreti.shadow_slave.capabilities.components.AspectComponent;
import net.goatmorreti.shadow_slave.capabilities.providers.AspectComponentProvider;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.List;

public class PhantomBarrageTechnique extends AbstractAspectAbility {

    private static final int BASE_ARROW_COUNT = 3;
    private static final int MAX_ARROW_COUNT = 10;

    public PhantomBarrageTechnique() {
        super(
                "phantom_barrage",
                80,    // cost or energy (adjust as needed)
                120,   // cooldown in ticks
                1,     // ability level
                List.of()
        );
    }

    @Override
    public boolean canActivate(LivingEntity user) {
        return user instanceof Player && hasEnoughSoulEssence(user) && !isOnCooldown(user);
    }

    @Override
    public void activate(LivingEntity user) {
        if (!(user instanceof Player player)) return;

        AspectComponent aspectComponent = player.getCapability(AspectComponentProvider.ASPECT).orElse(null);
        if (aspectComponent == null || aspectComponent.getAspectRank() == null) return;

        SoulRank rank = aspectComponent.getAspectRank().getSoulRank();

        int arrowCount = BASE_ARROW_COUNT + rank.ordinal(); // Increase arrows based on rank
        arrowCount = Math.min(arrowCount, MAX_ARROW_COUNT); // Cap max arrows

        Level world = user.level();

        // Shoot arrows in a spread pattern
        float spreadAngle = 15.0f; // degrees between arrows
        float halfSpread = spreadAngle * (arrowCount - 1) / 2f;

        for (int i = 0; i < arrowCount; i++) {
            Phantom_Arrow_Entity arrow = new Phantom_Arrow_Entity(world, user);
            arrow.setOwner(user);

            // Calculate angle offset for spread
            float angleOffset = -halfSpread + spreadAngle * i;

            // Set arrow velocity with angle offset (Y-axis rotation)
            // We use the player's look direction and rotate it by angleOffset
            float yaw = user.getYRot() + angleOffset;
            float pitch = user.getXRot();

            // Convert yaw/pitch to a direction vector
            double radYaw = Math.toRadians(-yaw);
            double radPitch = Math.toRadians(-pitch);
            double xDir = Math.sin(radYaw) * Math.cos(radPitch);
            double yDir = Math.sin(radPitch);
            double zDir = Math.cos(radYaw) * Math.cos(radPitch);

            // Set arrow velocity (adjust speed as desired)
            double speed = 2.5;
            arrow.setDeltaMovement(xDir * speed, yDir * speed, zDir * speed);
            arrow.setPos(user.getX(), user.getEyeY() - 0.1, user.getZ());

            if (!world.isClientSide) {
                world.addFreshEntity(arrow);
            }
        }
    }

    @Override public void onInputStart(LivingEntity user) {
        if (canActivate(user) && hasEnoughSoulEssence(user) && !isOnCooldown(user)) {
            activate(user);
            doCooldown(user);
            drainSoulEssence(user);
        }
    }

    @Override public void onInputRelease(LivingEntity user, int heldTicks) {}
    @Override public void tick(LivingEntity user) {}
    @Override public void clientTick(LivingEntity user) {}
    @Override public void onStart(LivingEntity user) {}
    @Override public void onEnd(LivingEntity user) {}
    @Override public void onInputCancel(LivingEntity user) {}
}
