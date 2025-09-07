package net.goatmorreti.aspect_cataclysm.abilities.drowned_herald.aspect_abilities;

import com.github.L_Ender.cataclysm.capabilities.TidalTentacleCapability;
import com.github.L_Ender.cataclysm.entity.projectile.Tidal_Tentacle_Entity;
import com.github.L_Ender.cataclysm.entity.util.TidalTentacleUtil;
import com.github.L_Ender.cataclysm.init.ModCapabilities;
import com.github.L_Ender.cataclysm.init.ModEntities;
import net.goatmorreti.shadow_slave.abilities.aspect_abilities.AbstractAspectAbility;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

import java.util.List;

public class TidalTentacleAbility extends AbstractAspectAbility {
    public TidalTentacleAbility() {
        super(
                "tidal_tentacle",
                40,     // Soul Essence Cost
                80,     // Cooldown
                1,      // Min Rank
                List.of()
        );
    }

    @Override
    public boolean canActivate(LivingEntity user) {
        System.out.println("[DEBUG] canActivate() called for " + user.getName().getString());
        // TODO: add any specific checks if needed
        return true;
    }

    @Override
    public void activate(LivingEntity user) {
        System.out.println("[DEBUG] activate() called for " + user.getName().getString());

        if (!(user.level() instanceof ServerLevel level)) {
            System.out.println("[DEBUG] Level is not ServerLevel. Aborting activation.");
            return;
        }

        LivingEntity target = findTarget(user, level);
        if (target == null) {
            System.out.println("[DEBUG] No valid target found.");
            return;
        }

        System.out.println("[DEBUG] Found target: " + target.getName().getString());

        launchTentacle(user, target, level);

        System.out.println("[DEBUG] Draining soul essence.");
        drainSoulEssence(user);

        System.out.println("[DEBUG] Applying cooldown.");
        doCooldown(user);
    }

    @Override
    public void onInputStart(LivingEntity user) {
        System.out.println("[DEBUG] onInputStart() called for " + user.getName().getString());

        if (!canActivate(user)) {
            System.out.println("[DEBUG] canActivate() returned false.");
            return;
        }
        if (!hasEnoughSoulEssence(user)) {
            System.out.println("[DEBUG] Not enough soul essence.");
            return;
        }
        if (isOnCooldown(user)) {
            System.out.println("[DEBUG] Ability is on cooldown.");
            return;
        }

        System.out.println("[DEBUG] Conditions met. Activating ability.");
        activate(user);
    }

    @Override public void onInputRelease(LivingEntity user, int heldTicks) {}
    @Override public void tick(LivingEntity user) {}
    @Override public void clientTick(LivingEntity user) {}
    @Override public void onStart(LivingEntity user) {}
    @Override public void onEnd(LivingEntity user) {}
    @Override public void onInputCancel(LivingEntity user) {}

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

        if (closest != null) {
            System.out.println("[DEBUG] findTarget() found: " + closest.getName().getString() + " at distance " + Math.sqrt(closestDist));
        } else {
            System.out.println("[DEBUG] findTarget() found no suitable target.");
        }

        return closest;
    }

    private void launchTentacle(LivingEntity caster, LivingEntity target, Level level) {
        TidalTentacleCapability.ITentacleCapability tentacleCap =
                ModCapabilities.getCapability(caster, ModCapabilities.TENTACLE_CAPABILITY);

        Tidal_Tentacle_Entity tentacle = ModEntities.TIDAL_TENTACLE.get().create(level);
        if (tentacle == null) {
            return;
        }

        tentacle.copyPosition(caster);
        tentacle.setCreatorEntityUUID(caster.getUUID());
        tentacle.setFromEntityID(caster.getId());
        tentacle.setToEntityID(target.getId());
        tentacle.setProgress(0.0F);

        level.addFreshEntity(tentacle);
        TidalTentacleUtil.setLastTentacle(caster, tentacle);

    }
}
