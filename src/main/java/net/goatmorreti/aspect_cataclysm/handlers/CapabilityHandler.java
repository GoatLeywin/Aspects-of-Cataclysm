package net.goatmorreti.aspect_cataclysm.handlers;

import net.goatmorreti.aspect_cataclysm.capabilities.components.AspectCataclysmComponent;
import net.goatmorreti.aspect_cataclysm.capabilities.providers.AspectCataclysmComponentProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
;import static net.goatmorreti.aspect_cataclysm.AspectCataclysm.MODID;

@Mod.EventBusSubscriber(modid = MODID)
public class CapabilityHandler {

    @SubscribeEvent
    public static void attachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            event.addCapability(
                    new ResourceLocation(MODID, "aspect_cataclysm"),
                    new AspectCataclysmComponentProvider()
            );
            System.out.println("AspectCataclysmComponent attached to player: " + event.getObject().getUUID());
        }
    }
}
