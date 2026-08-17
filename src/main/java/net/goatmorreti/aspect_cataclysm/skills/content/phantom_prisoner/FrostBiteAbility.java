package net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner;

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

/** A short frost-hardened edge to your strikes. */
public final class FrostBiteAbility {

    private static final int DURATION_TICKS = 200;
    private static final ResourceLocation ATTACK_MOD_UUID =
            ResourceLocation.fromNamespaceAndPath("aspect_cataclysm", "frost_bite/attack");

    private FrostBiteAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("frost_bite", "frost_bite", new FrostBiteBehavior())
                .cost(40).cooldown(160).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("frost_bite", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("frost_bite"))
                .layout(520, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class FrostBiteBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            AttributeInstance attack = user.getAttribute(Attributes.ATTACK_DAMAGE);
            if (attack != null && attack.getModifier(ATTACK_MOD_UUID) == null) {
                attack.addTransientModifier(new AttributeModifier(ATTACK_MOD_UUID, 2.0, AttributeModifier.Operation.ADD_VALUE));
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.POWDER_SNOW_BREAK, SoundSource.PLAYERS, 1.0f, 1.2f);
            serverLevel.sendParticles(ParticleTypes.SNOWFLAKE, user.getX(), user.getY() + 1, user.getZ(), 20, 0.4, 0.6, 0.4, 0.02);

            TaskSchedulerHelper.schedule(() -> {
                AttributeInstance attackNow = user.getAttribute(Attributes.ATTACK_DAMAGE);
                if (attackNow != null) attackNow.removeModifier(ATTACK_MOD_UUID);
            }, DURATION_TICKS);
        }
    }
}
