package net.goatmorreti.cataclysm_dawn_compat.abilities.phantom_prisoner;

import com.github.L_Ender.cataclysm.entity.effect.ScreenShake_Entity;
import com.github.L_Ender.cataclysm.entity.projectile.Axe_Blade_Entity;
import net.goatmorreti.shadow_slave.abilities.AbstractAspectAbility;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public class SoulWaveAbility extends AbstractAspectAbility {
    public SoulWaveAbility() {
        super(
                "soul_wave",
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
        int spellLevel = 1;
        int damage = 1;

        double theta = user.yBodyRot * (Math.PI / 180);
        theta += Math.PI * 2;

        float angleStep = 30.0F;

        for (int i = 0; i < (spellLevel + 3); i++) {
            float angle = (user.yBodyRot + (i - ((float) spellLevel / 2)) * angleStep);
            float rad = (float) Math.toRadians(angle);
            double dX = -Math.sin(rad);
            double dZ = Math.cos(rad);

            Axe_Blade_Entity axeBladeEntity = new Axe_Blade_Entity(user, dX, 0, dZ, level, damage, angle);
            axeBladeEntity.setPos(user.getX(), user.getY(0.15D), user.getZ());
            level.addFreshEntity(axeBladeEntity);
        }

        // Screen shake
        ScreenShake_Entity.ScreenShake(level, user.position(), 6.0F, 0.05F, 20, 20);
    }

    @Override
    public void onInputStart(LivingEntity user) {
        if (canActivate(user) && !isOnCooldown(user)) {
            activate(user);
            doCooldown(user);
        }
    }

    @Override
    public void onInputRelease(LivingEntity user, int heldTicks) {
        // Optional release logic
    }

    @Override
    public void tick(LivingEntity user) {
        // Optional tick logic
    }

    @Override
    public void clientTick(LivingEntity user) {
        // Optional client-side tick logic
    }

    @Override
    public void onStart(LivingEntity user) {
        // Optional startup logic
    }

    @Override
    public void onEnd(LivingEntity user) {
        // Optional cleanup logic
    }

    @Override
    public void onInputCancel(LivingEntity user) {
        // Optional cancellation logic
    }
}
