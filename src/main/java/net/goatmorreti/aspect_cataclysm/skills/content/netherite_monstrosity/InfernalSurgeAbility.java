package net.goatmorreti.aspect_cataclysm.skills.content.netherite_monstrosity;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.lostfromsleep.dots.helpers.BonusHelper;
import net.lostfromsleep.dots.helpers.TaskSchedulerHelper;
import net.lostfromsleep.dots.registry.BonusRegistry;
import net.lostfromsleep.dots.skills.SkillBehavior;
import net.lostfromsleep.dots.skills.SkillMode;
import net.lostfromsleep.dots.skills.SkillNode;
import net.lostfromsleep.dots.skills.SkillNodeType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.function.Consumer;

/** A short burst matching a Lava Power Cell overloading - bonus attack damage and fire resistance. */
public final class InfernalSurgeAbility {

    private static final int DURATION_TICKS = 200;
    private static final ResourceLocation ATTACK_MOD_UUID =
            ResourceLocation.fromNamespaceAndPath("aspect_cataclysm", "infernal_surge/attack");

    private InfernalSurgeAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("infernal_surge", "infernal_surge", new InfernalSurgeBehavior())
                .cost(60).cooldown(300).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("infernal_surge", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("infernal_surge"))
                .layout(1060, 150)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class InfernalSurgeBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            AttributeInstance attack = user.getAttribute(Attributes.ATTACK_DAMAGE);
            if (attack != null && attack.getModifier(ATTACK_MOD_UUID) == null) {
                attack.addTransientModifier(new AttributeModifier(ATTACK_MOD_UUID, 3.0, AttributeModifier.Operation.ADD_VALUE));
            }

            BonusHelper.addResistance(user, BonusRegistry.FIRE_RESISTANCE, 1.0F);

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.BLAZE_BURN, SoundSource.PLAYERS, 1.0f, 0.9f);
            serverLevel.sendParticles(ParticleTypes.LAVA, user.getX(), user.getY() + 1, user.getZ(), 20, 0.4, 0.6, 0.4, 0.05);

            TaskSchedulerHelper.schedule(() -> {
                AttributeInstance attackNow = user.getAttribute(Attributes.ATTACK_DAMAGE);
                if (attackNow != null) attackNow.removeModifier(ATTACK_MOD_UUID);
                BonusHelper.addResistance(user, BonusRegistry.FIRE_RESISTANCE, 0.0F);
            }, DURATION_TICKS);
        }
    }
}
