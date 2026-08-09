package net.goatmorreti.aspect_cataclysm.skills.content.ignis;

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

/** A coal of the hardest fire in the world flares back to life, mending you as it burns. */
public final class PhoenixEmberAbility {

    private PhoenixEmberAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("phoenix_ember", "phoenix_ember", new PhoenixEmberBehavior())
                .cost(90).cooldown(400).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("phoenix_ember", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("phoenix_ember"))
                .layout(860, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class PhoenixEmberBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            user.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 140, 2));
            user.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 200, 1));
            user.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 200, 0));

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 1.1f);
            serverLevel.sendParticles(ParticleTypes.FLAME, user.getX(), user.getY() + 1, user.getZ(), 40, 0.5, 0.8, 0.5, 0.05);
            serverLevel.sendParticles(ParticleTypes.END_ROD, user.getX(), user.getY() + 1, user.getZ(), 10, 0.3, 0.5, 0.3, 0.02);
        }
    }
}
