package net.goatmorreti.aspect_cataclysm.skills.content.ignis;

import com.github.L_Ender.cataclysm.util.CMDamageTypes;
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
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;

import java.util.function.Consumer;

/** A larger, slower eruption than Molten Wake - heavier damage, no knockback, just heat. */
public final class MagmaBurstAbility {

    private static final double RADIUS = 6.0;
    private static final float DAMAGE = 9.0F;
    private static final int FIRE_SECONDS = 6;

    private MagmaBurstAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("magma_burst", "magma_burst", new MagmaBurstBehavior())
                .cost(70).cooldown(200).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("magma_burst", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("magma_burst"))
                .layout(920, 150)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class MagmaBurstBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            DamageSource fire = CMDamageTypes.causeFlameStrikeDamage(user, user);
            AABB range = user.getBoundingBox().inflate(RADIUS);

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                target.hurt(fire, DAMAGE);
                target.setSecondsOnFire(FIRE_SECONDS);
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.LAVA_POP, SoundSource.PLAYERS, 1.2f, 0.8f);
            serverLevel.sendParticles(ParticleTypes.LAVA, user.getX(), user.getY() + 0.2, user.getZ(), 60, RADIUS / 2, 0.1, RADIUS / 2, 0.02);
            serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, user.getX(), user.getY() + 0.5, user.getZ(), 40, RADIUS / 2, 0.3, RADIUS / 2, 0.02);
        }
    }
}
