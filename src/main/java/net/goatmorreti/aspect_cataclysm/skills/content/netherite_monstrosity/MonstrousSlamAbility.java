package net.goatmorreti.aspect_cataclysm.skills.content.netherite_monstrosity;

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
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/**
 * A ground slam matching the Netherite Monstrosity's own bulk - a short, heavy knockback pulse
 * carrying real Cataclysm SHREDDER damage, the same type the boss's own claw attacks deal.
 */
public final class MonstrousSlamAbility {

    private static final double RADIUS = 4.5;
    private static final float DAMAGE = 5.0F;
    private static final double KNOCKBACK = 1.0;

    private MonstrousSlamAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("monstrous_slam", "monstrous_slam", new MonstrousSlamBehavior())
                .cost(50).cooldown(100).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("monstrous_slam", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("monstrous_slam"))
                .layout(1060, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class MonstrousSlamBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            DamageSource slam = CMDamageTypes.causeShredderDamage(user);
            AABB range = user.getBoundingBox().inflate(RADIUS);

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                target.hurt(slam, DAMAGE);

                Vec3 push = target.position().subtract(user.position()).normalize().scale(KNOCKBACK);
                target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.5, push.z));
                target.hurtMarked = true;
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 1.2f, 0.7f);
            serverLevel.sendParticles(ParticleTypes.EXPLOSION, user.getX(), user.getY(), user.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
            serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, user.getX(), user.getY() + 0.2, user.getZ(), 30, RADIUS / 2, 0.1, RADIUS / 2, 0.02);
        }
    }
}
