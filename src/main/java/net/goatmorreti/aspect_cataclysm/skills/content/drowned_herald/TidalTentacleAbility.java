package net.goatmorreti.aspect_cataclysm.skills.content.drowned_herald;

import com.github.L_Ender.cataclysm.entity.projectile.Tidal_Tentacle_Entity;
import com.github.L_Ender.cataclysm.entity.util.TidalTentacleUtil;
import com.github.L_Ender.cataclysm.init.ModEntities;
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
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

public final class TidalTentacleAbility {

    private TidalTentacleAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("tidal_tentacle", "tidal_tentacle", new TidalTentacleBehavior())
                .cost(40).cooldown(80).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("tidal_tentacle", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("tidal_tentacle"))
                .layout(650, 150)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class TidalTentacleBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel level)) return;

            LivingEntity target = findTarget(user, level);
            if (target == null) return;

            level.playSound(null, user.blockPosition(), SoundEvents.SQUID_SQUIRT, SoundSource.PLAYERS, 1.0f, 0.8f);
            level.sendParticles(ParticleTypes.BUBBLE, user.getX(), user.getY() + 0.5, user.getZ(), 15, 0.3, 0.3, 0.3, 0.05);

            launchTentacle(user, target, level);
        }

        private LivingEntity findTarget(LivingEntity caster, Level level) {
            LivingEntity closest = null;
            double closestDist = Double.MAX_VALUE;

            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, caster.getBoundingBox().inflate(16.0))) {
                if (e == caster) continue;
                if (caster.isAlliedTo(e)) continue;
                if (!(e instanceof Mob)) continue;
                if (!caster.hasLineOfSight(e)) continue;

                double dist = caster.distanceToSqr(e);
                if (dist < closestDist) {
                    closest = e;
                    closestDist = dist;
                }
            }

            return closest;
        }

        private void launchTentacle(LivingEntity caster, LivingEntity target, Level level) {
            Tidal_Tentacle_Entity tentacle = ModEntities.TIDAL_TENTACLE.get().create(level);
            if (tentacle == null) return;

            tentacle.copyPosition(caster);
            tentacle.setCreatorEntityUUID(caster.getUUID());
            tentacle.setFromEntityID(caster.getId());
            tentacle.setToEntityID(target.getId());
            tentacle.setProgress(0.0F);

            level.addFreshEntity(tentacle);
            TidalTentacleUtil.setLastTentacle(caster, tentacle);
        }
    }
}
