package net.goatmorreti.aspect_cataclysm.transformation;

import net.goatmorreti.shadow_slave.helpers.TaskSchedulerHelper;
import net.goatmorreti.shadow_slave.transformation.TransformationAbility;
import net.goatmorreti.shadow_slave.transformation.TransformationAnimations;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

/**
 * Plays Maledictus's flying halberd smash (its ATTACK_STATE ids 24 -> 25, see Maledictus_Entity)
 * on the player's render stand-in, timed to roughly match the real boss's own windup - purely
 * cosmetic, unlike the actual boss attack which also deals damage and destroys blocks.
 */
public class MaledictusHalberdSmashAbility implements TransformationAbility {

    private static final int WINDUP_TICKS = 60;
    private static final int SMASH_TICKS = 50;

    @Override
    public void activate(ServerPlayer player) {
        TransformationAnimations.playCustom(player, 24);
        TaskSchedulerHelper.schedule(() -> TransformationAnimations.playCustom(player, 25), WINDUP_TICKS);
        TaskSchedulerHelper.schedule(() -> TransformationAnimations.playCustom(player, 0), WINDUP_TICKS + SMASH_TICKS);
    }

    @Override
    public int getCooldownTicks() {
        return WINDUP_TICKS + SMASH_TICKS + 20;
    }

    @Override
    public Component getName() {
        return Component.literal("Flying Halberd Smash");
    }
}
