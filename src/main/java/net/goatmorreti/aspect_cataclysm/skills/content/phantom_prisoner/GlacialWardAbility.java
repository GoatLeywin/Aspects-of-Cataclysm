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

/** A shell of packed frost that absorbs the next hits. */
public final class GlacialWardAbility {

    private GlacialWardAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("glacial_ward", "glacial_ward", new GlacialWardBehavior())
                .cost(50).cooldown(200).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("glacial_ward", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("glacial_ward"))
                .layout(580, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class GlacialWardBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            user.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 400, 1));
            serverLevel.playSound(null, user.blockPosition(), SoundEvents.GLASS_PLACE, SoundSource.PLAYERS, 1.0f, 0.8f);
            serverLevel.sendParticles(ParticleTypes.ITEM_SNOWBALL, user.getX(), user.getY() + 1, user.getZ(), 25, 0.5, 0.7, 0.5, 0.05);
        }
    }
}
