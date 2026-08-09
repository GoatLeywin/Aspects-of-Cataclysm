package net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner;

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
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;

import java.util.function.Consumer;

/**
 * A burst of the same frost that once sealed Maledictus away, erupting from where you stand - the
 * damage itself is Maledictus's own curse (CMDamageTypes.MALEDICTIO), the same type SoulKingAbility's
 * transformation is built around, since this Element's whole identity is being his last echo.
 */
public final class FrozenThroneAbility {

    private static final double RADIUS = 6.0;
    private static final float DAMAGE = 8.0F;

    private FrozenThroneAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("frozen_throne", "frozen_throne", new FrozenThroneBehavior())
                .cost(80).cooldown(240).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("frozen_throne", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("frozen_throne"))
                .layout(520, 330)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class FrozenThroneBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            DamageSource curse = CMDamageTypes.causeMaledictioDamage(user);
            AABB range = user.getBoundingBox().inflate(RADIUS);

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                target.hurt(curse, DAMAGE);
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 160, 3));
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.EVOKER_CAST_SPELL, SoundSource.PLAYERS, 1.2f, 0.7f);
            serverLevel.sendParticles(ParticleTypes.SNOWFLAKE, user.getX(), user.getY() + 0.5, user.getZ(), 80, RADIUS / 2, 0.6, RADIUS / 2, 0.08);
            serverLevel.sendParticles(ParticleTypes.ITEM_SNOWBALL, user.getX(), user.getY() + 0.2, user.getZ(), 40, RADIUS / 2, 0.2, RADIUS / 2, 0.02);
        }
    }
}
