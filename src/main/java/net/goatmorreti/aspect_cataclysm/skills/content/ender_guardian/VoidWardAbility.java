package net.goatmorreti.aspect_cataclysm.skills.content.ender_guardian;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.helpers.TaskSchedulerHelper;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.goatmorreti.shadow_slave.skills.SkillBehavior;
import net.goatmorreti.shadow_slave.skills.SkillMode;
import net.goatmorreti.shadow_slave.skills.SkillNode;
import net.goatmorreti.shadow_slave.skills.SkillNodeType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;

import java.util.function.Consumer;

/** A brief ward of the same light that guards the Altar of Void. */
public final class VoidWardAbility {

    private static final int DURATION_TICKS = 300;

    private VoidWardAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("void_ward", "void_ward", new VoidWardBehavior())
                .cost(45).cooldown(220).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("void_ward", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("void_ward"))
                .layout(930, 30)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class VoidWardBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            BonusHelper.addResistance(user, BonusRegistry.CORRUPTION_RESISTANCE, 0.5F);
            serverLevel.sendParticles(ParticleTypes.END_ROD, user.getX(), user.getY() + 1, user.getZ(), 20, 0.4, 0.6, 0.4, 0.02);

            TaskSchedulerHelper.schedule(() -> BonusHelper.addResistance(user, BonusRegistry.CORRUPTION_RESISTANCE, 0.0F), DURATION_TICKS);
        }
    }
}
