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

import java.util.function.Consumer;

/** The full weight of the hardest fire in the world, brought down all at once. */
public final class CataclysmicPyreAbility {

    private static final double RADIUS = 8.0;
    private static final float DAMAGE = 16.0F;
    private static final int FIRE_SECONDS = 10;

    private CataclysmicPyreAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("cataclysmic_pyre", "cataclysmic_pyre", new CataclysmicPyreBehavior())
                .cost(120).cooldown(400).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("cataclysmic_pyre", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("cataclysmic_pyre"))
                .layout(800, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class CataclysmicPyreBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            DamageSource fire = CMDamageTypes.causeFlameStrikeDamage(user, user);
            AABB range = user.getBoundingBox().inflate(RADIUS);

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                target.hurt(fire, DAMAGE);
                target.igniteForSeconds(FIRE_SECONDS);
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 1.5f, 0.8f);
            serverLevel.sendParticles(ParticleTypes.EXPLOSION_EMITTER, user.getX(), user.getY(), user.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
            serverLevel.sendParticles(ParticleTypes.LAVA, user.getX(), user.getY() + 0.2, user.getZ(), 100, RADIUS / 2, 0.1, RADIUS / 2, 0.02);
        }
    }
}
