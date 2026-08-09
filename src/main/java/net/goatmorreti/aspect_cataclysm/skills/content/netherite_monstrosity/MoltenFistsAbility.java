package net.goatmorreti.aspect_cataclysm.skills.content.netherite_monstrosity;

import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.shadow_slave.helpers.TaskSchedulerHelper;
import net.goatmorreti.shadow_slave.skills.SkillBehavior;
import net.goatmorreti.shadow_slave.skills.SkillMode;
import net.goatmorreti.shadow_slave.skills.SkillNode;
import net.goatmorreti.shadow_slave.skills.SkillNodeType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.function.Consumer;

/** Overload the lava power cell again - your strikes ignite for a while. */
public final class MoltenFistsAbility {

    private static final int DURATION_TICKS = 200;
    private static final UUID ATTACK_MOD_UUID =
            UUID.nameUUIDFromBytes("aspect_cataclysm:molten_fists/attack".getBytes(StandardCharsets.UTF_8));

    private MoltenFistsAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("molten_fists", "molten_fists", new MoltenFistsBehavior())
                .cost(50).cooldown(220).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("molten_fists", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("molten_fists"))
                .layout(1060, 150)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class MoltenFistsBehavior implements SkillBehavior {
        @Override
        public void activate(LivingEntity user) {
            if (!(user.level() instanceof ServerLevel serverLevel)) return;

            AttributeInstance attack = user.getAttribute(Attributes.ATTACK_DAMAGE);
            if (attack != null && attack.getModifier(ATTACK_MOD_UUID) == null) {
                attack.addTransientModifier(new AttributeModifier(ATTACK_MOD_UUID, "Molten Fists Attack", 2.5, AttributeModifier.Operation.ADDITION));
            }

            for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, user.getBoundingBox().inflate(2.5), e -> e != user && e.isAlive())) {
                target.setSecondsOnFire(3);
            }

            serverLevel.playSound(null, user.blockPosition(), SoundEvents.MAGMA_CUBE_SQUISH, SoundSource.PLAYERS, 1.0f, 0.8f);
            serverLevel.sendParticles(ParticleTypes.LAVA, user.getX(), user.getY() + 1, user.getZ(), 15, 0.3, 0.4, 0.3, 0.01);

            TaskSchedulerHelper.schedule(() -> {
                AttributeInstance attackNow = user.getAttribute(Attributes.ATTACK_DAMAGE);
                if (attackNow != null) attackNow.removeModifier(ATTACK_MOD_UUID);
            }, DURATION_TICKS);
        }
    }
}
