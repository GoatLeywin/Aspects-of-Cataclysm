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

public final class PhantomCoatAbility {

    private PhantomCoatAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("phantom_coat", "phantom_coat", new PhantomCoatBehavior())
                .cost(50).cooldown(60).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("phantom_coat", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("phantom_coat"))
                .layout(520, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class PhantomCoatBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (user.hasEffect(ModEffects.SOUL_INFUSED.get())) {
                user.removeEffect(ModEffects.SOUL_INFUSED.get());
                if (user.level() instanceof ServerLevel serverLevel) {
                    serverLevel.playSound(null, user.blockPosition(), SoundEvents.SOUL_ESCAPE, SoundSource.PLAYERS, 1.0f, 1.0f);
                }
                return;
            }

            int amplifier = 0;
            if (user instanceof Player player) {
                AspectComponent aspectComponent = player.getCapability(AspectComponentProvider.ASPECT).orElse(null);
                if (aspectComponent != null && aspectComponent.getAspectRank() != null) {
                    SoulRank rank = aspectComponent.getAspectRank().getSoulRank();
                    amplifier = rank.ordinal() + 1; // Sleeper = 0 -> amp 1, Awakened = 1 -> amp 2, etc.
                }
            }

            user.addEffect(new MobEffectInstance(ModEffects.SOUL_INFUSED.get(), 3600, amplifier));

            if (user.level() instanceof ServerLevel serverLevel) {
                serverLevel.playSound(null, user.blockPosition(), SoundEvents.WITHER_AMBIENT, SoundSource.PLAYERS, 1.0f, 1.2f);
                serverLevel.sendParticles(ParticleTypes.SOUL, user.getX(), user.getY() + 1, user.getZ(), 20, 0.4, 0.6, 0.4, 0.02);
            }
        }
    }
}
