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
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/** Cinders rain down on a marked patch of ground for a few seconds. */
public final class AshfallAbility {

    private static final double RADIUS = 4.0;
    private static final float DAMAGE_PER_TICK = 2.0F;
    private static final int TICK_INTERVAL = 10;
    private static final int WAVES = 4;

    private AshfallAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("ashfall", "ashfall", new AshfallBehavior())
                .cost(55).cooldown(200).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("ashfall", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("ashfall"))
                .layout(860, 150)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class AshfallBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            Vec3 center = user.position().add(user.getLookAngle().multiply(1, 0, 1).normalize().scale(6.0));
            DamageSource fire = CMDamageTypes.causeFlameStrikeDamage(user, user);

            serverLevel.playSound(null, center.x, center.y, center.z, SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 1.0f, 0.8f);

            for (int wave = 0; wave < WAVES; wave++) {
                TaskSchedulerHelper.schedule(() -> {
                    if (!(user.level() instanceof ServerLevel level)) return;
                    AABB range = new AABB(center, center).inflate(RADIUS);
                    for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                        target.hurt(fire, DAMAGE_PER_TICK);
                        target.setSecondsOnFire(2);
                    }
                    level.playSound(null, center.x, center.y, center.z, SoundEvents.GENERIC_BURN, SoundSource.PLAYERS, 0.8f, 1.0f);
                    level.sendParticles(ParticleTypes.LAVA, center.x, center.y + 3, center.z, 15, RADIUS / 2, 0.2, RADIUS / 2, 0.02);
                }, wave * TICK_INTERVAL);
            }

            serverLevel.sendParticles(ParticleTypes.FLAME, center.x, center.y + 0.2, center.z, 30, RADIUS / 2, 0.1, RADIUS / 2, 0.02);
        }
    }
}
