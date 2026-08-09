package net.goatmorreti.aspect_cataclysm.skills.content.ignis;

import net.goatmorreti.shadow_slave.skills.SkillNode;

import java.util.function.Consumer;

public final class IgnisContent {

    private IgnisContent() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        InfernalBarrageAbility.register(registrar);
        EmberShieldAbility.register(registrar);
        CinderStepAbility.register(registrar);

        ScorchingGripAbility.register(registrar);
        AshfallAbility.register(registrar);
        HeatwaveAbility.register(registrar);

        MoltenWakeAbility.register(registrar);
        MagmaBurstAbility.register(registrar);
        FlareDashAbility.register(registrar);

        CataclysmicPyreAbility.register(registrar);
        PhoenixEmberAbility.register(registrar);
        InfernosWrathAbility.register(registrar);
    }
}
