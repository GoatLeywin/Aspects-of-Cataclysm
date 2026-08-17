package net.goatmorreti.aspect_cataclysm.skills.content.ignis;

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

/** Wreathes your hands in fire - your grip alone starts fights other weapons can't. */
public final class ScorchingGripAbility {

    private static final int DURATION_TICKS = 200;
    private static final ResourceLocation ATTACK_MOD_UUID =
            ResourceLocation.fromNamespaceAndPath("aspect_cataclysm", "scorching_grip/attack");

    private ScorchingGripAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("scorching_grip", "scorching_grip", new ScorchingGripBehavior())
                .cost(45).cooldown(180).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("scorching_grip", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("scorching_grip"))
                .layout(860, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class ScorchingGripBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            AttributeInstance attack = user.getAttribute(Attributes.ATTACK_DAMAGE);
            if (attack != null && attack.getModifier(ATTACK_MOD_UUID) == null) {
                attack.addTransientModifier(new AttributeModifier(ATTACK_MOD_UUID, 2.0, AttributeModifier.Operation.ADD_VALUE));
            }

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, user.getBoundingBox().inflate(2.5), e -> e != user && e.isAlive())) {
                target.igniteForSeconds(4);
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 0.8f, 1.3f);
            serverLevel.sendParticles(ParticleTypes.SMALL_FLAME, user.getX(), user.getY() + 1, user.getZ(), 15, 0.3, 0.4, 0.3, 0.01);

            TaskSchedulerHelper.schedule(() -> {
                AttributeInstance attackNow = user.getAttribute(Attributes.ATTACK_DAMAGE);
                if (attackNow != null) attackNow.removeModifier(ATTACK_MOD_UUID);
            }, DURATION_TICKS);
        }
    }
}
