package net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.aspect_cataclysm.registry.ModEffects;
import net.goatmorreti.shadow_slave.aspects.AbstractAspectRank.SoulRank;
import net.goatmorreti.shadow_slave.capabilities.components.AspectComponent;
import net.goatmorreti.shadow_slave.capabilities.providers.AspectComponentProvider;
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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.function.Consumer;

public final class PhantomFormAbility {

    private PhantomFormAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("phantom_form", "phantom_form", new PhantomFormBehavior())
                .cost(50).cooldown(60).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("phantom_form", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("phantom_form"))
                .layout(520, 150)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class PhantomFormBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (user.hasEffect(ModEffects.PHANTOM_FORM.get())) {
                user.removeEffect(ModEffects.PHANTOM_FORM.get());
                if (user.level() instanceof ServerLevel serverLevel) {
                    serverLevel.playSound(null, user.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0f, 1.3f);
                }
                return;
            }

            int amplifier = 0;
            if (user instanceof Player player) {
                AspectComponent aspectComponent = player.getCapability(AspectComponentProvider.ASPECT).orElse(null);
                if (aspectComponent != null && aspectComponent.getAspectRank() != null) {
                    SoulRank rank = aspectComponent.getAspectRank().getSoulRank();
                    amplifier = rank.ordinal() + 1; // Sleeper = 0 -> amp 1, Awakened = 1 -> amp 2, Master = 2 -> amp 3, etc.
                }
            }

            user.addEffect(new MobEffectInstance(ModEffects.PHANTOM_FORM.get(), 3600 * Math.max(amplifier, 1))); // 3 minutes * amplifier

            if (user.level() instanceof ServerLevel serverLevel) {
                serverLevel.playSound(null, user.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0f, 0.8f);
                serverLevel.sendParticles(ParticleTypes.PORTAL, user.getX(), user.getY() + 1, user.getZ(), 30, 0.4, 0.6, 0.4, 0.05);
            }
        }
    }
}
