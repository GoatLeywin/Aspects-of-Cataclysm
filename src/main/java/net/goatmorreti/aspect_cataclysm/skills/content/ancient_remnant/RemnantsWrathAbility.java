package net.goatmorreti.aspect_cataclysm.skills.content.ancient_remnant;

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

import java.util.function.Consumer;

/** The full weight of something ancient and furious erupts outward, tearing at everything nearby. */
public final class RemnantsWrathAbility {

    private static final double RADIUS = 7.0;
    private static final float DAMAGE = 12.0F;

    private RemnantsWrathAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("remnants_wrath", "remnants_wrath", new RemnantsWrathBehavior())
                .cost(90).cooldown(300).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("remnants_wrath", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("remnants_wrath"))
                .layout(1190, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class RemnantsWrathBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            DamageSource penetrate = CMDamageTypes.causePenetrateDamage(user);
            AABB range = user.getBoundingBox().inflate(RADIUS);

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                target.hurt(penetrate, DAMAGE);
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 1.3f, 0.7f);
            serverLevel.sendParticles(ParticleTypes.SCULK_SOUL, user.getX(), user.getY() + 1, user.getZ(), 60, RADIUS / 2, 0.6, RADIUS / 2, 0.08);
            serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, user.getX(), user.getY() + 0.2, user.getZ(), 30, RADIUS / 2, 0.1, RADIUS / 2, 0.02);
        }
    }
}
