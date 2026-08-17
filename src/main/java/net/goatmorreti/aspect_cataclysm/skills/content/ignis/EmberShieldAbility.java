package net.goatmorreti.aspect_cataclysm.skills.content.ignis;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.lostfromsleep.dots.helpers.BonusHelper;
import net.lostfromsleep.dots.helpers.TaskSchedulerHelper;
import net.lostfromsleep.dots.registry.BonusRegistry;
import net.lostfromsleep.dots.skills.SkillBehavior;
import net.lostfromsleep.dots.skills.SkillMode;
import net.lostfromsleep.dots.skills.SkillNode;
import net.lostfromsleep.dots.skills.SkillNodeType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;

import java.util.function.Consumer;

/** A brief shell of Ignis's own heat, warding off flame entirely for a moment - hot enough to melt away any frost that had already taken hold. */
public final class EmberShieldAbility {

    private static final int DURATION_TICKS = 300;

    private EmberShieldAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("ember_shield", "ember_shield", new EmberShieldBehavior())
                .cost(40).cooldown(220).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("ember_shield", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("ember_shield"))
                .layout(800, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class EmberShieldBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            BonusHelper.addResistance(user, BonusRegistry.FIRE_RESISTANCE, 1.0F);
            serverLevel.playSound(null, user.blockPosition(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 1.0f, 1.1f);
            serverLevel.sendParticles(ParticleTypes.FLAME, user.getX(), user.getY() + 1, user.getZ(), 20, 0.4, 0.6, 0.4, 0.01);
            user.setTicksFrozen(0);

            TaskSchedulerHelper.schedule(() -> BonusHelper.addResistance(user, BonusRegistry.FIRE_RESISTANCE, 0.0F), DURATION_TICKS);
        }
    }
}
