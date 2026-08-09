package net.goatmorreti.aspect_cataclysm.skills.content.netherite_monstrosity;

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

/** Brace like the Monstrosity's own bulk - damage barely registers for a moment. */
public final class IronBulwarkAbility {

    private IronBulwarkAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("iron_bulwark", "iron_bulwark", new IronBulwarkBehavior())
                .cost(45).cooldown(240).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("iron_bulwark", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("iron_bulwark"))
                .layout(1060, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class IronBulwarkBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            user.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 140, 1));
            serverLevel.playSound(null, user.blockPosition(), SoundEvents.NETHERITE_BLOCK_HIT, SoundSource.PLAYERS, 1.0f, 0.9f);
            serverLevel.sendParticles(ParticleTypes.CRIT, user.getX(), user.getY() + 1, user.getZ(), 20, 0.4, 0.6, 0.4, 0.02);
        }
    }
}
