package net.goatmorreti.aspect_cataclysm.skills.content.ignis;

import com.github.L_Ender.cataclysm.util.CMDamageTypes;
import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.shadow_slave.helpers.TaskSchedulerHelper;
import net.goatmorreti.shadow_slave.skills.SkillBehavior;
import net.goatmorreti.shadow_slave.skills.SkillMode;
import net.goatmorreti.shadow_slave.skills.SkillNode;
import net.goatmorreti.shadow_slave.skills.SkillNodeType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;

import java.util.function.Consumer;

/** A channeled burn that keeps eating away at everything nearby for several seconds. */
public final class InfernosWrathAbility {

    private static final double RADIUS = 5.0;
    private static final float DAMAGE_PER_TICK = 3.0F;
    private static final int TICK_INTERVAL = 20;
    private static final int PULSES = 5;

    private InfernosWrathAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("infernos_wrath", "infernos_wrath", new InfernosWrathBehavior())
                .cost(100).cooldown(400).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("infernos_wrath", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("infernos_wrath"))
                .layout(920, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class InfernosWrathBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            DamageSource fire = CMDamageTypes.causeFlameStrikeDamage(user, user);

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.BLAZE_AMBIENT, SoundSource.PLAYERS, 1.3f, 0.7f);

            for (int pulse = 1; pulse <= PULSES; pulse++) {
                TaskSchedulerHelper.schedule(() -> {
                    if (!(user.level() instanceof ServerLevel level)) return;
                    AABB range = user.getBoundingBox().inflate(RADIUS);
                    for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                        target.hurt(fire, DAMAGE_PER_TICK);
                        target.setSecondsOnFire(2);
                    }
                    level.playSound(null, user.blockPosition(), SoundEvents.GENERIC_BURN, SoundSource.PLAYERS, 0.8f, 1.0f);
                    level.sendParticles(ParticleTypes.FLAME, user.getX(), user.getY() + 0.5, user.getZ(), 30, RADIUS / 2, 0.4, RADIUS / 2, 0.03);
                }, pulse * TICK_INTERVAL);
            }
        }
    }
}
