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

/** Whatever the Ancient Remnant is, it doesn't die easy - borrow a piece of that endurance. */
public final class EternalGuardAbility {

    private EternalGuardAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("eternal_guard", "eternal_guard", new EternalGuardBehavior())
                .cost(80).cooldown(320).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("eternal_guard", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("eternal_guard"))
                .layout(1250, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class EternalGuardBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            user.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 300, 2));
            user.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 0));

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 0.8f);
            serverLevel.sendParticles(ParticleTypes.SOUL, user.getX(), user.getY() + 1, user.getZ(), 40, 0.4, 0.7, 0.4, 0.05);
        }
    }
}
