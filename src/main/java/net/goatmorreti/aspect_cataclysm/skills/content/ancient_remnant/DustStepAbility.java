package net.goatmorreti.aspect_cataclysm.skills.content.ancient_remnant;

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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/**
 * Crumble into dust and reform a short distance away, tearing through anything between with the
 * same real Cataclysm PENETRATE damage Ancient Spear Throw and Remnant's Wrath use.
 */
public final class DustStepAbility {

    private static final double DISTANCE = 8.0;
    private static final float DAMAGE = 5.0F;

    private DustStepAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("dust_step", "dust_step", new DustStepBehavior())
                .cost(45).cooldown(150).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("dust_step", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("dust_step"))
                .layout(1190, 150)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class DustStepBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            Vec3 start = user.position();
            Vec3 forward = user.getLookAngle().multiply(1, 0, 1).normalize();
            Vec3 destination = start.add(forward.scale(DISTANCE));

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class,
                    user.getBoundingBox().expandTowards(destination.subtract(start)).inflate(1.0), e -> e != user && e.isAlive())) {
                target.hurt(CMDamageTypes.causePenetrateDamage(user), DAMAGE);
            }

            user.teleportTo(destination.x, destination.y, destination.z);
            user.fallDistance = 0;

            serverLevel.playSound(null, destination.x, destination.y, destination.z, SoundEvents.SAND_BREAK, SoundSource.PLAYERS, 1.0f, 0.9f);
            serverLevel.sendParticles(ParticleTypes.SNEEZE, destination.x, destination.y + 0.5, destination.z, 25, 0.4, 0.5, 0.4, 0.02);
        }
    }
}
