package net.goatmorreti.aspect_cataclysm.skills.content.ender_guardian;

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

/** A burst of every beam the Ender Guardian would have fired, all at once, around you. */
public final class AltarsJudgmentAbility {

    private static final double RADIUS = 6.0;
    private static final float DAMAGE = 10.0F;

    private AltarsJudgmentAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("altars_judgment", "altars_judgment", new AltarsJudgmentBehavior())
                .cost(90).cooldown(300).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("altars_judgment", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("altars_judgment"))
                .layout(990, 210)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class AltarsJudgmentBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            DamageSource laser = CMDamageTypes.causeLaserDamage(user, user);
            AABB range = user.getBoundingBox().inflate(RADIUS);

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
                target.hurt(laser, DAMAGE);
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.WARDEN_SONIC_BOOM, SoundSource.PLAYERS, 1.2f, 0.8f);
            serverLevel.sendParticles(ParticleTypes.END_ROD, user.getX(), user.getY() + 1, user.getZ(), 80, RADIUS / 2, 0.6, RADIUS / 2, 0.1);

            // A ring of beams bursting outward, matching the "every beam at once" flavor.
            double cx = user.getX();
            double cy = user.getY() + 0.1;
            double cz = user.getZ();
            int points = (int) (RADIUS * 4);
            for (int i = 0; i < points; i++) {
                double angle = (Math.PI * 2 / points) * i;
                double x = cx + Math.cos(angle) * RADIUS;
                double z = cz + Math.sin(angle) * RADIUS;
                serverLevel.sendParticles(ParticleTypes.REVERSE_PORTAL, x, cy, z, 1, 0, 0.05, 0, 0.02);
            }
        }
    }
}
