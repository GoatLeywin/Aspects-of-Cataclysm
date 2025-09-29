package net.goatmorreti.aspect_cataclysm.handlers;

import net.goatmorreti.aspect_cataclysm.capabilities.components.AspectCataclysmComponent;
import net.goatmorreti.aspect_cataclysm.capabilities.providers.AspectCataclysmComponentProvider;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static net.goatmorreti.aspect_cataclysm.AspectCataclysm.MODID;


@Mod.EventBusSubscriber(modid = MODID)
public class PlayerDataHandler {

    private static final String ASPECT_CATACLYSM_KEY = "aspect_cataclysm_data";

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (event.isWasDeath()) {
            event.getOriginal().getCapability(AspectCataclysmComponentProvider.ASPECT_CATACLYSM).ifPresent(original -> {
                event.getEntity().getCapability(AspectCataclysmComponentProvider.ASPECT_CATACLYSM).ifPresent(clone -> {
                    clone.readFromNBT(original.writeToNBT());
                });
            });
        }
    }

    @SubscribeEvent
    public static void onPlayerSave(PlayerEvent.SaveToFile event) {
        CompoundTag playerData = event.getEntity().getPersistentData();

        event.getEntity().getCapability(AspectCataclysmComponentProvider.ASPECT_CATACLYSM).ifPresent(component -> {
            playerData.put(ASPECT_CATACLYSM_KEY, component.writeToNBT());
        });
    }

    @SubscribeEvent
    public static void onPlayerLoad(PlayerEvent.LoadFromFile event) {
        CompoundTag playerData = event.getEntity().getPersistentData();

        event.getEntity().getCapability(AspectCataclysmComponentProvider.ASPECT_CATACLYSM).ifPresent(component -> {
            if (playerData.contains(ASPECT_CATACLYSM_KEY)) {
                component.readFromNBT(playerData.getCompound(ASPECT_CATACLYSM_KEY));
            }
        });
    }
}
