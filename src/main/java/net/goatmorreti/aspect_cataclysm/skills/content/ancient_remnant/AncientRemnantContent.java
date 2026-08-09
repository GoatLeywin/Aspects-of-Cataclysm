package net.goatmorreti.aspect_cataclysm.skills.content.ancient_remnant;

import net.goatmorreti.shadow_slave.skills.SkillNode;

import java.util.function.Consumer;

public final class AncientRemnantContent {

    private AncientRemnantContent() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        AncientSpearThrowAbility.register(registrar);
        BoneWardAbility.register(registrar);
        SandveilAbility.register(registrar);

        CursedGraspAbility.register(registrar);
        TombReachAbility.register(registrar);
        DustStepAbility.register(registrar);

        RemnantsRoarAbility.register(registrar);
        RemnantsWrathAbility.register(registrar);
        EternalGuardAbility.register(registrar);
    }
}
