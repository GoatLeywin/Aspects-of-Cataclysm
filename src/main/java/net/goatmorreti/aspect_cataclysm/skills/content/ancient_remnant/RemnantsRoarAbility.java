package net.goatmorreti.aspect_cataclysm.skills.content.ancient_remnant;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.shadow_slave.skills.SkillBehavior;
import net.goatmorreti.shadow_slave.skills.SkillMode;
import net.goatmorreti.shadow_slave.skills.SkillNode;
import net.goatmorreti.shadow_slave.skills.SkillNodeType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;

import java.util.function.Consumer;

/** A roar matching the Ancient Remnant's own presence - saps the fight out of everything nearby. */
public final class RemnantsRoarAbility {

    private static final double RADIUS = 8.0;

    private RemnantsRoarAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("remnants_roar", "remnants_roar", new RemnantsRoarBehavior())
                .cost(70).cooldown(200).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("remnants_roar", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("remnants_roar"))
                .layout(1190, 150)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class RemnantsRoarBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            AABB range = user.getBoundingBox().inflate(RADIUS);
            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 140, 1));
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 140, 1));
            }

            serverLevel.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.WARDEN_ROAR, user.getSoundSource(), 1.5F, 0.6F);
            serverLevel.sendParticles(ParticleTypes.SCULK_SOUL, user.getX(), user.getY() + 1, user.getZ(), 20, RADIUS / 3, 0.5, RADIUS / 3, 0.05);
        }
    }
}
