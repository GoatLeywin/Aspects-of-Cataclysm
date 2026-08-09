package net.goatmorreti.aspect_cataclysm.skills.content.ender_guardian;

import net.goatmorreti.shadow_slave.skills.SkillNode;

import java.util.function.Consumer;

public final class EnderGuardianContent {

    private EnderGuardianContent() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        VoidBeamAbility.register(registrar);
        VoidWardAbility.register(registrar);
        NullPulseAbility.register(registrar);

        AltarStepAbility.register(registrar);
        GuardiansGazeAbility.register(registrar);
        FractureStepAbility.register(registrar);

        CataclysmicBeamAbility.register(registrar);
        AltarsJudgmentAbility.register(registrar);
        VoidwalkersVeilAbility.register(registrar);
    }
}
