package net.goatmorreti.aspect_cataclysm.procedures;

import net.goatmorreti.aspect_cataclysm.capabilities.components.AspectCataclysmComponent;
import net.goatmorreti.aspect_cataclysm.capabilities.providers.AspectCataclysmComponentProvider;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Iterator;
import java.util.List;
import java.util.UUID;

@Mod.EventBusSubscriber
public class SummonLinkHandler {

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.player.level() instanceof ServerLevel serverLevel)) return;

        ServerPlayer player = (ServerPlayer) event.player;

        player.getCapability(AspectCataclysmComponentProvider.ASPECT_CATACLYSM).ifPresent(component -> {
            List<AspectCataclysmComponent.SummonPair> summons = component.getSummons();

            if (summons.isEmpty()) {
                return;
            }

            Iterator<AspectCataclysmComponent.SummonPair> iterator = summons.iterator();
            while (iterator.hasNext()) {
                AspectCataclysmComponent.SummonPair pair = iterator.next();
                UUID summonID = pair.getSummon();
                UUID controllerID = pair.getController();

                Entity summonEntity = serverLevel.getEntity(summonID);
                Entity controllerEntity = serverLevel.getEntity(controllerID);

                boolean summonDead = (summonEntity == null || !summonEntity.isAlive());
                boolean controllerDead = (controllerEntity == null || !controllerEntity.isAlive());

                if (summonDead && !controllerDead) {
                    controllerEntity.kill();
                    iterator.remove();
                } else if (controllerDead && !summonDead) {
                    summonEntity.kill();
                    iterator.remove();
                } else if (summonDead && controllerDead) {
                    iterator.remove();
                } else {
                    syncSummonTarget(summonEntity, controllerEntity);
                }
            }
        });
    }

    private static void syncSummonTarget(Entity summonEntity, Entity controllerEntity) {
        if (!(summonEntity instanceof Mob summonMob)) return;
        if (!(controllerEntity instanceof Mob controllerLiving)) return;

        LivingEntity controllerTarget = controllerLiving.getTarget();
        if (controllerTarget != null) {
            double reach = 1.0 + summonMob.getBbWidth();
            if (summonMob.distanceTo(controllerTarget) <= reach) {
                summonMob.swing(InteractionHand.MAIN_HAND);
                summonMob.doHurtTarget(controllerTarget);
            }
        }
    }

}
