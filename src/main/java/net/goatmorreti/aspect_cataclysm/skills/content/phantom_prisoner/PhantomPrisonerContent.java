package net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner;

import net.goatmorreti.shadow_slave.skills.SkillNode;

import java.util.function.Consumer;

public final class PhantomPrisonerContent {

    private PhantomPrisonerContent() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        PhantomCoatAbility.register(registrar);
        FrostBiteAbility.register(registrar);
        GlacialWardAbility.register(registrar);

        PhantomFormAbility.register(registrar);
        WintersGraspAbility.register(registrar);
        HollowStrideAbility.register(registrar);

        // Phantom Barrage, Soul Wave and Phantom Blades register themselves as modes on the
        // "phantom_control" node from within PhantomControlAbility.register, not as their own nodes.
        PhantomControlAbility.register(registrar);
        SoulKingAbility.register(registrar);
        FrozenThroneAbility.register(registrar);
    }
}
