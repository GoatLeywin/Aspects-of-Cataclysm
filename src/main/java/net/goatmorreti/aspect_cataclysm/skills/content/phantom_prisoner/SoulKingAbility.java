package net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner;

import com.github.L_Ender.cataclysm.init.ModEntities;
import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.shadow_slave.capabilities.providers.SoulCoreComponentProvider;
import net.goatmorreti.shadow_slave.handlers.TransformationHandler;
import net.goatmorreti.shadow_slave.helpers.TaskSchedulerHelper;
import net.goatmorreti.shadow_slave.skills.SkillBehavior;
import net.goatmorreti.shadow_slave.skills.SkillMode;
import net.goatmorreti.shadow_slave.skills.SkillNode;
import net.goatmorreti.shadow_slave.skills.SkillNodeType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;

import java.util.function.Consumer;

/**
 * Rebuilt on Shadow-Slave's transformation system: rather than a bespoke transform, this requests
 * the Maledictus transformation (see TransformationHandler; any registered mob is available to
 * anyone, there's no per-player unlock gate), then drains soul essence every tick to sustain it -
 * reverting on its own once essence runs dry.
 */
public final class SoulKingAbility {

    private static final double DRAIN_PER_TICK = 10;

    private SoulKingAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("soul_king", "soul_king", new SoulKingBehavior())
                .cost(500).cooldown(600).masteryGain(0.5f)
                .build();

        registrar.accept(SkillNode.builder("soul_king", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("soul_king"))
                .layout(520, 270)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class SoulKingBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user instanceof ServerPlayer player)) return;

            EntityType<?> maledictus = ModEntities.MALEDICTUS.get();
            ResourceLocation maledictusId = EntityType.getKey(maledictus);

            if (TransformationHandler.getTransformationType(player) == maledictus) {
                TransformationHandler.requestTransformation(player, null);
                return;
            }

            TransformationHandler.requestTransformation(player, maledictusId);

            TaskSchedulerHelper.scheduleWhile(
                    () -> player.getCapability(SoulCoreComponentProvider.SOUL_CORE)
                            .map(soul -> soul.getSoulEssence() >= DRAIN_PER_TICK)
                            .orElse(false)
                            && TransformationHandler.getTransformationType(player) == maledictus,
                    tick -> player.getCapability(SoulCoreComponentProvider.SOUL_CORE).ifPresent(soul -> {
                        soul.drainSoulEssence(DRAIN_PER_TICK);
                        if (soul.getSoulEssence() < DRAIN_PER_TICK) {
                            TransformationHandler.requestTransformation(player, null);
                        }
                    })
            );
        }
    }
}
