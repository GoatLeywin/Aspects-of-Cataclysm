package net.goatmorreti.aspect_cataclysm.skills.content.drowned_herald;

import com.github.L_Ender.cataclysm.init.ModEntities;
import com.github.L_Ender.cataclysm.init.ModItems;
import net.goatmorreti.aspect_cataclysm.AspectCataclysm;
import net.goatmorreti.shadow_slave.entities.echo.IEchoEntity;
import net.goatmorreti.shadow_slave.goals.EchoFollowOwnerGoal;
import net.goatmorreti.shadow_slave.goals.EchoHurtByTargetGoal;
import net.goatmorreti.shadow_slave.goals.EchoOwnerHurtByTargetGoal;
import net.goatmorreti.shadow_slave.goals.EchoOwnerHurtTargetGoal;
import net.goatmorreti.shadow_slave.goals.EchoTeammateHurtByTargetGoal;
import net.goatmorreti.shadow_slave.skills.SkillBehavior;
import net.goatmorreti.shadow_slave.skills.SkillMode;
import net.goatmorreti.shadow_slave.skills.SkillNode;
import net.goatmorreti.shadow_slave.skills.SkillNodeType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;

import java.util.List;
import java.util.function.Consumer;

public final class CallTheDeepAbility {

    private static final String TEAM_PREFIX = "dots_echo_";

    private static final List<EntityType<? extends Mob>> POSSIBLE_SUMMONS = List.of(
            ModEntities.DEEPLING.get(),
            ModEntities.DEEPLING_BRUTE.get(),
            ModEntities.DEEPLING_PRIEST.get(),
            ModEntities.DEEPLING_WARLOCK.get()
    );

    private CallTheDeepAbility() {
    }

    public static void register(Consumer<SkillNode> registrar) {
        SkillMode mode = SkillMode.builder("call_the_deep", "call_the_deep", new CallTheDeepBehavior())
                .cost(50).cooldown(60).masteryGain(1f)
                .build();

        registrar.accept(SkillNode.builder("call_the_deep", SkillNodeType.ASPECT_ABILITY)
                .icon(icon("call_the_deep"))
                .layout(650, 90)
                .mode(mode)
                .build());
    }

    private static ResourceLocation icon(String name) {
        return new ResourceLocation(AspectCataclysm.MODID, "textures/gui/skills/" + name + ".png");
    }

    private static final class CallTheDeepBehavior implements SkillBehavior {
        @Override
        public boolean canActivate(LivingEntity user) {
            return user instanceof ServerPlayer;
        }

        @Override
        public void activate(LivingEntity user) {
            if (!(user instanceof ServerPlayer player)) return;
            if (!(player.level() instanceof ServerLevel serverLevel)) return;

            RandomSource random = serverLevel.getRandom();
            int count = 3 + random.nextInt(3);

            serverLevel.playSound(null, player.blockPosition(), SoundEvents.ELDER_GUARDIAN_AMBIENT, SoundSource.PLAYERS, 1.3f, 0.7f);

            for (int i = 0; i < count; i++) {
                EntityType<? extends Mob> summonType = POSSIBLE_SUMMONS.get(random.nextInt(POSSIBLE_SUMMONS.size()));
                Mob summoned = summonType.create(serverLevel);
                if (summoned == null) continue;

                double offsetX = (random.nextDouble() - 0.5) * 4.0;
                double offsetZ = (random.nextDouble() - 0.5) * 4.0;
                summoned.moveTo(player.getX() + offsetX, player.getY(), player.getZ() + offsetZ, player.getYRot(), 0.0F);
                equip(summoned, summonType);

                if (!serverLevel.addFreshEntity(summoned)) continue;

                serverLevel.sendParticles(ParticleTypes.BUBBLE_COLUMN_UP, summoned.getX(), summoned.getY(), summoned.getZ(), 25, 0.3, 0.6, 0.3, 0.05);
                bindAsAlly(player, summoned);
            }
        }

        private void equip(Mob summoned, EntityType<? extends Mob> type) {
            if (type == ModEntities.DEEPLING.get()) {
                summoned.setItemInHand(InteractionHand.MAIN_HAND, ModItems.CORAL_SPEAR.get().getDefaultInstance());
            } else if (type == ModEntities.DEEPLING_BRUTE.get()) {
                summoned.setItemInHand(InteractionHand.MAIN_HAND, ModItems.CORAL_BARDICHE.get().getDefaultInstance());
            } else if (type == ModEntities.DEEPLING_PRIEST.get() || type == ModEntities.DEEPLING_WARLOCK.get()) {
                summoned.setItemInHand(InteractionHand.MAIN_HAND, ModItems.ATHAME.get().getDefaultInstance());
            }
        }

        private void bindAsAlly(ServerPlayer owner, Mob echo) {
            if (!(echo instanceof IEchoEntity echoData)) return;

            echoData.setEchoOwner(owner.getUUID());
            echoData.setEchoState(IEchoEntity.EchoState.FOLLOW);
            echo.setPersistenceRequired();

            addToOwnerTeam(owner, echo);

            echo.targetSelector.removeAllGoals(goal -> true);

            EchoOwnerHurtByTargetGoal hurtByGoal = new EchoOwnerHurtByTargetGoal(echo);
            EchoHurtByTargetGoal selfDefenseGoal = new EchoHurtByTargetGoal(echo);
            EchoTeammateHurtByTargetGoal assistGoal = new EchoTeammateHurtByTargetGoal(echo);
            EchoOwnerHurtTargetGoal hurtGoal = new EchoOwnerHurtTargetGoal(echo);
            echo.targetSelector.addGoal(1, hurtByGoal);
            echo.targetSelector.addGoal(2, selfDefenseGoal);
            echo.targetSelector.addGoal(3, assistGoal);
            echo.targetSelector.addGoal(4, hurtGoal);
            echoData.getInjectedTargetGoals().add(hurtByGoal);
            echoData.getInjectedTargetGoals().add(selfDefenseGoal);
            echoData.getInjectedTargetGoals().add(assistGoal);
            echoData.getInjectedTargetGoals().add(hurtGoal);

            EchoFollowOwnerGoal followGoal = new EchoFollowOwnerGoal(echo);
            echo.goalSelector.addGoal(3, followGoal);
            echoData.getInjectedGoals().add(followGoal);
        }

        private void addToOwnerTeam(ServerPlayer owner, Mob echo) {
            Scoreboard scoreboard = owner.serverLevel().getScoreboard();
            String teamName = teamName(owner);
            PlayerTeam team = scoreboard.getPlayerTeam(teamName);
            if (team == null) {
                team = scoreboard.addPlayerTeam(teamName);
            }
            scoreboard.addPlayerToTeam(echo.getStringUUID(), team);
        }

        private String teamName(ServerPlayer owner) {
            String uuid = owner.getStringUUID().replace("-", "");
            return TEAM_PREFIX + uuid.substring(0, Math.min(10, uuid.length()));
        }
    }
}
