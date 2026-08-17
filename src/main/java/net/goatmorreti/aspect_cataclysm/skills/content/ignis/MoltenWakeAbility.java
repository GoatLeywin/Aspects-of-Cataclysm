package net.goatmorreti.aspect_cataclysm.skills.content.ignis;

import com.github.L_Ender.cataclysm.util.CMDamageTypes;
import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.lostfromsleep.dots.skills.SkillBehavior;
import net.lostfromsleep.dots.skills.SkillMode;
import net.lostfromsleep.dots.skills.SkillNode;
import net.lostfromsleep.dots.skills.SkillNodeType;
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

/** A self-centered pulse of Ignis's own flame - ignites and knocks back everything nearby. */
public final class MoltenWakeAbility {

    private static final double RADIUS = 5.0;
    private static final float DAMAGE = 4.0F;
    private static final int FIRE_SECONDS = 4;
    private static final double KNOCKBACK = 0.8;

    private MoltenWakeAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("molten_wake", "molten_wake", new MoltenWakeBehavior())
                .cost(70).cooldown(140).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("molten_wake", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("molten_wake"))
                .layout(800, 150)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class MoltenWakeBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            DamageSource fire = CMDamageTypes.causeFlameStrikeDamage(user, user);
            AABB range = user.getBoundingBox().inflate(RADIUS);

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                target.hurt(fire, DAMAGE);
                target.igniteForSeconds(FIRE_SECONDS);

                Vec3 push = target.position().subtract(user.position()).normalize().scale(KNOCKBACK);
                target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.3, push.z));
                target.hurtMarked = true;
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 0.8f, 1.2f);
            serverLevel.sendParticles(ParticleTypes.LAVA, user.getX(), user.getY() + 0.5, user.getZ(), 40, RADIUS / 2, 0.3, RADIUS / 2, 0.02);
            serverLevel.sendParticles(ParticleTypes.FLAME, user.getX(), user.getY() + 0.5, user.getZ(), 60, RADIUS / 2, 0.5, RADIUS / 2, 0.05);
        }
    }
}
