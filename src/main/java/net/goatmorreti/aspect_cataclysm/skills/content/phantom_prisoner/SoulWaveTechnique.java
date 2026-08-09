package net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner;

import com.github.L_Ender.cataclysm.entity.effect.ScreenShake_Entity;
import com.github.L_Ender.cataclysm.entity.projectile.Axe_Blade_Entity;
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
public final class SoulWaveTechnique {

    private SoulWaveTechnique() {
    }

    public static SkillMode buildMode() {
        return SkillMode.builder("soul_wave", "phantom_control", new SoulWaveBehavior())
                .cost(50).cooldown(100).masteryGain(1f)
                .build();
    }

    private static final class SoulWaveBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            Level level = user.level();

            SoulRank rank = SoulRank.Master;

            if (user instanceof Player player) {
                AspectComponent aspectComponent = player.getCapability(AspectComponentProvider.ASPECT).orElse(null);
                if (aspectComponent != null && aspectComponent.getAspectRank() != null) {
                    rank = aspectComponent.getAspectRank().getSoulRank();
                }
            }

            int spellLevel = 1;
            int baseDamage = 1;
            int damage = baseDamage;

            if (rank.ordinal() >= SoulRank.Master.ordinal()) {
                damage *= 2;
            }

            float angleStep = 30.0F;

            if (level instanceof ServerLevel serverLevel) {
                serverLevel.playSound(null, user.blockPosition(), SoundEvents.WITHER_SHOOT, SoundSource.PLAYERS, 1.0f, 1.1f);
                serverLevel.sendParticles(ParticleTypes.SOUL, user.getX(), user.getY() + 0.3, user.getZ(), 20, 0.4, 0.2, 0.4, 0.02);
            }

            for (int i = 0; i < (spellLevel + 3); i++) {
                float angle = (user.yBodyRot + (i - ((float) spellLevel / 2)) * angleStep);
                shootWave(user, level, damage, angle);
            }

            if (rank.ordinal() >= SoulRank.Master.ordinal()) {
                for (int i = 0; i < (spellLevel + 3); i++) {
                    float angle = (user.yBodyRot + (i - ((float) spellLevel / 2)) * angleStep) + 180F;
                    shootWave(user, level, damage, angle);
                }
            }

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
    }
}
