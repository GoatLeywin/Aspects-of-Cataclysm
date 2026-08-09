package net.goatmorreti.aspect_cataclysm.skills.content.ancient_remnant;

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
import net.minecraft.world.entity.LivingEntity;

import java.util.List;
import java.util.function.Consumer;

/** Old bones remember old wards - a brief guard against whatever eats at the soul, old enough to shake off whatever curse currently clings to you. */
public final class BoneWardAbility {

    private static final int DURATION_TICKS = 300;

    private BoneWardAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("bone_ward", "bone_ward", new BoneWardBehavior())
                .cost(40).cooldown(200).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("bone_ward", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("bone_ward"))
                .layout(1190, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class BoneWardBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            BonusHelper.addResistance(user, BonusRegistry.SOUL_RESISTANCE, 0.5F);
            serverLevel.playSound(null, user.blockPosition(), SoundEvents.SKELETON_STEP, SoundSource.PLAYERS, 1.0f, 0.8f);
            serverLevel.sendParticles(ParticleTypes.SOUL, user.getX(), user.getY() + 1, user.getZ(), 20, 0.4, 0.6, 0.4, 0.02);

            List<MobEffectInstance> harmful = user.getActiveEffects().stream()
                    .filter(effect -> !effect.getEffect().isBeneficial())
                    .toList();
            if (!harmful.isEmpty()) {
                user.removeEffect(harmful.get(0).getEffect());
            }

            TaskSchedulerHelper.schedule(() -> BonusHelper.addResistance(user, BonusRegistry.SOUL_RESISTANCE, 0.0F), DURATION_TICKS);
        }
    }
}
