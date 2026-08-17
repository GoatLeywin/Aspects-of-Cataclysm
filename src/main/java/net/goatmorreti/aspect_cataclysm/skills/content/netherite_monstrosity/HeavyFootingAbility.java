package net.goatmorreti.aspect_cataclysm.skills.content.netherite_monstrosity;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.lostfromsleep.dots.helpers.TaskSchedulerHelper;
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
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.function.Consumer;

/** Plant your feet like the Monstrosity's own bulk - nothing is knocking you anywhere for a while. */
public final class HeavyFootingAbility {

    private static final int DURATION_TICKS = 200;
    private static final ResourceLocation KNOCKBACK_MOD_UUID =
            ResourceLocation.fromNamespaceAndPath("aspect_cataclysm", "heavy_footing/knockback");

    private HeavyFootingAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("heavy_footing", "heavy_footing", new HeavyFootingBehavior())
                .cost(40).cooldown(220).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("heavy_footing", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("heavy_footing"))
                .layout(1120, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class HeavyFootingBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            AttributeInstance knockback = user.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
            if (knockback != null && knockback.getModifier(KNOCKBACK_MOD_UUID) == null) {
                knockback.addTransientModifier(new AttributeModifier(KNOCKBACK_MOD_UUID, 1.0, AttributeModifier.Operation.ADD_VALUE));
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.NETHERITE_BLOCK_STEP, SoundSource.PLAYERS, 1.3f, 0.7f);
            serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, user.getX(), user.getY(), user.getZ(), 15, 0.5, 0.1, 0.5, 0.01);

            TaskSchedulerHelper.schedule(() -> {
                AttributeInstance knockbackNow = user.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
                if (knockbackNow != null) knockbackNow.removeModifier(KNOCKBACK_MOD_UUID);
            }, DURATION_TICKS);
        }
    }
}
