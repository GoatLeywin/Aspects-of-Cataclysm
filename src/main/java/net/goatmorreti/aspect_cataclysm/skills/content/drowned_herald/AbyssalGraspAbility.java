package net.goatmorreti.aspect_cataclysm.skills.content.drowned_herald;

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
 * The crushing weight of the ocean floor, pressed down onto everything nearby - carries real
 * Cataclysm STORM_BRINGER damage, the same surge Scylla's own storm magic answers to out at sea.
 */
public final class AbyssalGraspAbility {

    private static final double RADIUS = 6.0;
    private static final float DAMAGE = 5.0F;

    private AbyssalGraspAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("abyssal_grasp", "abyssal_grasp", new AbyssalGraspBehavior())
                .cost(55).cooldown(160).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("abyssal_grasp", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("abyssal_grasp"))
                .layout(650, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class AbyssalGraspBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            DamageSource pressure = CMDamageTypes.causeStormBringerDamage(user, user);
            AABB range = user.getBoundingBox().inflate(RADIUS);

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                target.hurt(pressure, DAMAGE);
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 2));
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.ELDER_GUARDIAN_CURSE, SoundSource.PLAYERS, 1.0f, 0.7f);
            serverLevel.sendParticles(ParticleTypes.BUBBLE, user.getX(), user.getY() + 0.5, user.getZ(), 50, RADIUS / 2, 0.5, RADIUS / 2, 0.05);
        }
    }
}
