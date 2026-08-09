package net.goatmorreti.aspect_cataclysm.skills.content.ancient_remnant;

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

/** Vanish into a swirl of sand for a moment, quick and hard to pin down. */
public final class SandveilAbility {

    private SandveilAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("sandveil", "sandveil", new SandveilBehavior())
                .cost(40).cooldown(160).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("sandveil", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("sandveil"))
                .layout(1250, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class SandveilBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            user.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 1));
            user.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 60, 0));

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.SAND_FALL, SoundSource.PLAYERS, 1.0f, 1.1f);
            serverLevel.sendParticles(ParticleTypes.SNEEZE, user.getX(), user.getY() + 0.5, user.getZ(), 30, 0.4, 0.3, 0.4, 0.02);
        }
    }
}
