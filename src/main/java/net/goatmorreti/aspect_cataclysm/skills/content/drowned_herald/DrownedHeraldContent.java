package net.goatmorreti.aspect_cataclysm.skills.content.drowned_herald;

import net.goatmorreti.shadow_slave.skills.SkillNode;

import java.util.function.Consumer;

public final class DrownedHeraldContent {

    private DrownedHeraldContent() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        CallTheDeepAbility.register(registrar);
        CoralWardAbility.register(registrar);
        RiptidePullAbility.register(registrar);

        TidalTentacleAbility.register(registrar);
        AbyssalGraspAbility.register(registrar);
        LeviathansMawAbility.register(registrar);
    }
}
