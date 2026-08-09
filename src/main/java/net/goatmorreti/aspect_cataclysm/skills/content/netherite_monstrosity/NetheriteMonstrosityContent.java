package net.goatmorreti.aspect_cataclysm.skills.content.netherite_monstrosity;

import net.goatmorreti.shadow_slave.skills.SkillNode;

import java.util.function.Consumer;

public final class NetheriteMonstrosityContent {

    private NetheriteMonstrosityContent() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        MonstrousSlamAbility.register(registrar);
        IronBulwarkAbility.register(registrar);
        HeavyFootingAbility.register(registrar);

        InfernalSurgeAbility.register(registrar);
        MoltenFistsAbility.register(registrar);
        WreckingChargeAbility.register(registrar);
    }
}
