package net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.lostfromsleep.dots.skills.SkillNode;
import net.lostfromsleep.dots.skills.SkillNodeType;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Consumer;

/**
 * One node holding three independently-slottable modes - Phantom Barrage, Soul Wave and Phantom
 * Blades - rather than three separate child nodes each gated behind a mastery threshold on this
 * one (SkillMode-level UnlockRequirements aren't consulted anywhere at runtime; only SkillNode
 * parent/child requirements are, via SkillTreeHelper). All three unlock together with this node.
 */
public final class PhantomControlAbility {

    private PhantomControlAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        registrar.accept(SkillNode.builder("phantom_control", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("phantom_control"))
                .layout(520, 210)
                .mode(PhantomBarrageTechnique.buildMode())
                .mode(SoulWaveTechnique.buildMode())
                .mode(PhantomBladesTechnique.buildMode())
                .build());
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }
}
