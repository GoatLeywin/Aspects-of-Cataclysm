package net.goatmorreti.aspect_cataclysm.abilities.phantom_prisoner.techniques;

import com.github.L_Ender.cataclysm.entity.effect.ScreenShake_Entity;
import com.github.L_Ender.cataclysm.entity.projectile.Axe_Blade_Entity;
import net.goatmorreti.shadow_slave.abilities.AbstractAbility;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank;
import net.goatmorreti.shadow_slave.capabilities.components.AspectComponent;
import net.goatmorreti.shadow_slave.capabilities.providers.AspectComponentProvider;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class SoulWaveTechnique extends AbstractAbility {
    public SoulWaveTechnique() {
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

        AbstractAspectRank.SoulRank rank = AbstractAspectRank.SoulRank.Master;

        if (user instanceof Player player) {
            AspectComponent aspectComponent = player.getCapability(AspectComponentProvider.ASPECT).orElse(null);
            if (aspectComponent != null && aspectComponent.getAspectRank() != null) {
                rank = aspectComponent.getAspectRank().getSoulRank();
            }
        }

        int spellLevel = 1;
        int baseDamage = 1;
        int damage = baseDamage;

        if (rank.ordinal() >= AbstractAspectRank.SoulRank.Saint.ordinal()) {
            damage *= 2;
        }

        float angleStep = 30.0F;

        // Forward waves
        for (int i = 0; i < (spellLevel + 3); i++) {
            float angle = (user.yBodyRot + (i - ((float) spellLevel / 2)) * angleStep);
            shootWave(user, level, damage, angle);
        }

        // Backward waves for SAINT+
        if (rank.ordinal() >= AbstractAspectRank.SoulRank.Saint.ordinal()) {
            for (int i = 0; i < (spellLevel + 3); i++) {
                float angle = (user.yBodyRot + (i - ((float) spellLevel / 2)) * angleStep) + 180F;
                shootWave(user, level, damage, angle);
            }
        }

        // Screen shake
        ScreenShake_Entity.ScreenShake(level, user.position(), 6.0F, 0.05F, 20, 20);
    }

    private void shootWave(LivingEntity user, Level level, int damage, float angle) {
        float rad = (float) Math.toRadians(angle);
        double dX = -Math.sin(rad);
        double dZ = Math.cos(rad);

        Axe_Blade_Entity axeBladeEntity = new Axe_Blade_Entity(user, dX, 0, dZ, level, damage, angle);
        axeBladeEntity.setPos(user.getX(), user.getY(0.15D), user.getZ());
        level.addFreshEntity(axeBladeEntity);
    }

    @Override
    public void onInputStart(LivingEntity user) {
        if (canActivate(user) && !isOnCooldown(user) && hasEnoughSoulEssence(user)) {
            activate(user);
            doCooldown(user);
            drainSoulEssence(user);
        }
    }

    @Override
    public void onInputRelease(LivingEntity user, int heldTicks) {}

    @Override
    public void tick(LivingEntity user) {}

    @Override
    public void clientTick(LivingEntity user) {}

    @Override
    public void onStart(LivingEntity user) {}

    @Override
    public void onEnd(LivingEntity user) {}

    @Override
    public void onInputCancel(LivingEntity user) {}
}
