package net.goatmorreti.aspect_cataclysm;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.goatmorreti.aspect_cataclysm.client.PhantomFormLayer;
import net.goatmorreti.aspect_cataclysm.client.SoulInfusedLayer;
import net.goatmorreti.aspect_cataclysm.registry.AspectCataclysmRegistry;
import net.goatmorreti.aspect_cataclysm.registry.ModEffects;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

@Mod(AspectCataclysm.MODID)
public class AspectCataclysm {
    public static final String MODID = "aspect_cataclysm";

    public AspectCataclysm() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(ClientSetup::onClientSetup);

        ModEffects.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);  // only if needed for other events
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        AspectCataclysmRegistry.registerAspects();
        AspectCataclysmRegistry.registerAbilties();
        AspectCataclysmRegistry.registerBonuses();
    }

    public static class ClientSetup {
        public static void onClientSetup(FMLClientSetupEvent event) {
            FMLJavaModLoadingContext.get().getModEventBus().addListener(ClientSetup::onAddLayers);
        }

        public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
            for (String skin : event.getSkins()) {
                PlayerRenderer renderer = event.getSkin(skin);
                if (renderer != null) {
                    renderer.addLayer(new SoulInfusedLayer<>(renderer));
                    renderer.addLayer(new PhantomFormLayer(renderer));

                }
            }
        }
    }
}

