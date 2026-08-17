package net.goatmorreti.aspect_cataclysm.skills.content.drowned_herald;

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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/** A current that drags everything nearby toward you. */
public final class RiptidePullAbility {

    private static final double RADIUS = 6.0;
    private static final double PULL_STRENGTH = 0.6;

    private RiptidePullAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("riptide_pull", "riptide_pull", new RiptidePullBehavior())
                .cost(45).cooldown(160).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("riptide_pull", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("riptide_pull"))
                .layout(710, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class RiptidePullBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            AABB range = user.getBoundingBox().inflate(RADIUS);
            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                Vec3 pull = user.position().subtract(target.position()).normalize().scale(PULL_STRENGTH);
                target.setDeltaMovement(target.getDeltaMovement().add(pull.x, 0.2, pull.z));
                target.hurtMarked = true;
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.TRIDENT_RIPTIDE_2.value(), SoundSource.PLAYERS, 1.0f, 1.0f);
            serverLevel.sendParticles(ParticleTypes.BUBBLE_COLUMN_UP, user.getX(), user.getY() + 0.2, user.getZ(), 40, RADIUS / 2, 0.2, RADIUS / 2, 0.05);
        }
    }
}
