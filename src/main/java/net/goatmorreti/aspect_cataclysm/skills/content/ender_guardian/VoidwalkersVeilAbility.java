package net.goatmorreti.aspect_cataclysm.skills.content.ender_guardian;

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

/** Half-step out of reality for a moment - damage barely reaches you, and you move like it doesn't matter. */
public final class VoidwalkersVeilAbility {

    private VoidwalkersVeilAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("voidwalkers_veil", "voidwalkers_veil", new VoidwalkersVeilBehavior())
                .cost(80).cooldown(320).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("voidwalkers_veil", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("voidwalkers_veil"))
                .layout(1050, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class VoidwalkersVeilBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            user.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 1));
            user.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 1));

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.SHULKER_CLOSE, SoundSource.PLAYERS, 1.0f, 0.9f);
            serverLevel.sendParticles(ParticleTypes.PORTAL, user.getX(), user.getY() + 1, user.getZ(), 40, 0.4, 0.7, 0.4, 0.1);
        }
    }
}
