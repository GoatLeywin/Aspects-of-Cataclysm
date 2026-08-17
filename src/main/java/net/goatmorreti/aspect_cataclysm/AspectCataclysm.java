package net.goatmorreti.aspect_cataclysm;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.goatmorreti.aspect_cataclysm.client.PhantomFormLayer;
import net.goatmorreti.aspect_cataclysm.client.SoulInfusedLayer;
import net.goatmorreti.aspect_cataclysm.effects.PhantomFormEffectListener;
import net.goatmorreti.aspect_cataclysm.transformation.MaledictusTransformationAnimations;
import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.aspect_cataclysm.registry.ModEffects;
import net.lostfromsleep.dots.api.AddonRegistrationEvent;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.common.NeoForge;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

@Mod(AspectCataclysm.MODID)
public class AspectCataclysm {
    public static final String MODID = "aspect_cataclysm";

    public AspectCataclysm(IEventBus modEventBus) {
        modEventBus.addListener(ClientSetup::onClientSetup);
        modEventBus.addListener(ClientSetup::onAddLayers);

        ModEffects.register(modEventBus);

        NeoForge.EVENT_BUS.addListener(this::onAddonRegistration);
        PhantomFormEffectListener.register(NeoForge.EVENT_BUS);
    }

    /**
     * Registered here (constructor) rather than a FMLCommonSetupEvent handler, and firing on
     * Shadow-Slave's AddonRegistrationEvent rather than our own lifecycle events, per that event's
     * javadoc: every mod's constructor completes before any mod's FMLCommonSetupEvent fires, so
     * this listener is guaranteed to already be registered by the time Shadow-Slave posts the
     * event from the end of its own commonSetup - regardless of mod load order.
     */
    private void onAddonRegistration(final AddonRegistrationEvent event) {
        AspectCataclysmRegistry.registerAspects();
        AspectCataclysmRegistry.registerAbilties();
        AspectCataclysmRegistry.registerBonuses();
        AspectCataclysmRegistry.registerTransformationAbilities();
        AspectCataclysmRegistry.registerAttributes();
        AspectCataclysmRegistry.registerEnchantments();
        AspectCataclysmRegistry.registerMemoryArmorSets();
    }

    public static class ClientSetup {
        public static void onClientSetup(FMLClientSetupEvent event) {
            MaledictusTransformationAnimations.register();
        }

        public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
            for (PlayerSkin.Model skin : event.getSkins()) {
                PlayerRenderer renderer = event.getSkin(skin);
                if (renderer != null) {
                    renderer.addLayer(new SoulInfusedLayer<>(renderer));
                    renderer.addLayer(new PhantomFormLayer(renderer));

                }
            }
        }
    }
}
