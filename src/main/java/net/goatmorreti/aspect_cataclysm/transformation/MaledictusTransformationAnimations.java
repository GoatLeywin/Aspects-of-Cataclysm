package net.goatmorreti.aspect_cataclysm.transformation;

import com.github.L_Ender.cataclysm.entity.InternalAnimationMonster.IABossMonsters.Maledictus.Maledictus_Entity;
import com.github.L_Ender.cataclysm.init.ModEntities;
import net.goatmorreti.shadow_slave.api.TransformationAPI;

/**
 * Client-side wiring for MaledictusHalberdSmashAbility's animation ids: relays them onto the
 * player's Maledictus render stand-in via its own ATTACK_STATE (see Maledictus_Entity's
 * onSyncedDataUpdated), the same mechanism the real boss uses.
 */
public final class MaledictusTransformationAnimations {

    private MaledictusTransformationAnimations() {
    }

    public static void register() {
        TransformationAPI.registerCustomAnimationHandler(ModEntities.MALEDICTUS.get(), (entity, id) -> {
            if (entity instanceof Maledictus_Entity maledictus) {
                maledictus.setAttackState(id);
            }
        });
    }
}
