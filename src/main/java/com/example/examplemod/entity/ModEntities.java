package com.example.examplemod.entity;

import com.example.examplemod.ThePossessiveKnocker;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(
                    ForgeRegistries.ENTITY_TYPES,
                    ThePossessiveKnocker.MOD_ID
            );

    public static final RegistryObject<EntityType<PossessiveKnockerEntity>>
            POSSESSIVE_KNOCKER =
            ENTITY_TYPES.register(
                    "possessive_knocker",
                    () -> EntityType.Builder.of(
                                    PossessiveKnockerEntity::new,
                                    MobCategory.CREATURE
                            )
                            .sized(0.6F, 1.8F)
                            .build("possessive_knocker")
            );

    public static void register(IEventBus modEventBus) {
        ENTITY_TYPES.register(modEventBus);
    }
}