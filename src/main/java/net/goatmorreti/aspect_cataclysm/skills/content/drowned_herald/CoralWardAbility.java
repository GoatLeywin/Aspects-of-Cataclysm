package net.goatmorreti.aspect_cataclysm.skills.content.drowned_herald;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.helpers.TaskSchedulerHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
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

/** A ward of coral-hardened tribute, warding off the drowned court's own corruption for a time - and breathing easy in its depths besides. */
public final class CoralWardAbility {

    private static final int DURATION_TICKS = 300;

    private CoralWardAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("coral_ward", "coral_ward", new CoralWardBehavior())
                .cost(45).cooldown(200).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("coral_ward", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("coral_ward"))
                .layout(650, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class CoralWardBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            BonusHelper.addResistance(user, BonusRegistry.CORRUPTION_RESISTANCE, 0.5F);
            serverLevel.playSound(null, user.blockPosition(), SoundEvents.CONDUIT_ACTIVATE, SoundSource.PLAYERS, 1.0f, 1.0f);
            serverLevel.sendParticles(ParticleTypes.NAUTILUS, user.getX(), user.getY() + 1, user.getZ(), 20, 0.4, 0.6, 0.4, 0.02);
            user.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, DURATION_TICKS, 0));

            TaskSchedulerHelper.schedule(() -> BonusHelper.addResistance(user, BonusRegistry.CORRUPTION_RESISTANCE, 0.0F), DURATION_TICKS);
        }
    }
}
