package net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner;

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
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

import java.util.function.Consumer;

/** Slip half out of the world for a moment, quick and unseen. */
public final class HollowStrideAbility {

    private HollowStrideAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("hollow_stride", "hollow_stride", new HollowStrideBehavior())
                .cost(40).cooldown(160).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("hollow_stride", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("hollow_stride"))
                .layout(580, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class HollowStrideBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            user.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 1));
            user.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 60, 0));

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.VEX_CHARGE, SoundSource.PLAYERS, 1.0f, 1.1f);
            serverLevel.sendParticles(ParticleTypes.CLOUD, user.getX(), user.getY() + 1, user.getZ(), 15, 0.3, 0.5, 0.3, 0.02);
        }
    }
}
