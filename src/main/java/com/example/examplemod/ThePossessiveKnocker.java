
package com.example.examplemod;

import com.example.examplemod.entity.ModEntities;
import com.example.examplemod.entity.PossessiveKnockerEntity;
import com.example.examplemod.item.ModItems;
import com.example.examplemod.network.NetworkHandler;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ThePossessiveKnocker.MOD_ID)
public class ThePossessiveKnocker {

    public static final String MOD_ID = "thepossessiveknocker";

    @SuppressWarnings("removal")
    public ThePossessiveKnocker() {

        IEventBus modEventBus =
                FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        modEventBus.addListener(this::registerAttributes);
        modEventBus.addListener(this::addCreative);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC, "thepossessiveknocker-common.toml");

        NetworkHandler.register();
    }

    private void registerAttributes(
            EntityAttributeCreationEvent event
    ) {
        event.put(
                ModEntities.POSSESSIVE_KNOCKER.get(),
                PossessiveKnockerEntity.createAttributes().build()
        );
    }

    private void addCreative(
            BuildCreativeModeTabContentsEvent event
    ) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.KNOCKER_JOURNAL);
        }
    }
}
