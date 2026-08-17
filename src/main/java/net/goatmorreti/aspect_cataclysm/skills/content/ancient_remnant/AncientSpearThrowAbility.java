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
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

/** A spear-cast matching the Ancient Remnant's own reach - real Cataclysm PENETRATE damage plus a lingering Weakness. */
public final class AncientSpearThrowAbility {

    private static final double RANGE = 16.0;
    private static final float DAMAGE = 7.0F;

    private AncientSpearThrowAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("ancient_spear_throw", "ancient_spear_throw", new AncientSpearThrowBehavior())
                .cost(50).cooldown(80).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("ancient_spear_throw", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("ancient_spear_throw"))
                .layout(1190, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class AncientSpearThrowBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            LivingEntity target = findTarget(user, serverLevel);
            if (target == null) return;

            DamageSource penetrate = CMDamageTypes.causePenetrateDamage(user);
            target.hurt(penetrate, DAMAGE);
            target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 1));

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.TRIDENT_THROW.value(), SoundSource.PLAYERS, 1.0f, 0.8f);
            serverLevel.sendParticles(ParticleTypes.CRIT, target.getX(), target.getY(1.0), target.getZ(), 15, 0.3, 0.3, 0.3, 0.1);
        }

        private LivingEntity findTarget(LivingEntity caster, Level level) {
            LivingEntity closest = null;
            double closestDist = Double.MAX_VALUE;

            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, caster.getBoundingBox().inflate(RANGE))) {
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
    }
}
