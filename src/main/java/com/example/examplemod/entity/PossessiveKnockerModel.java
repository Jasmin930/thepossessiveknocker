package com.example.examplemod.entity;

import com.example.examplemod.ThePossessiveKnocker;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PossessiveKnockerModel extends GeoModel<PossessiveKnockerEntity> {

    @Override
    public ResourceLocation getModelResource(PossessiveKnockerEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(
                ThePossessiveKnocker.MOD_ID,
                "geo/possessive_knocker.geo.json"
        );
    }

    @Override
    public ResourceLocation getTextureResource(PossessiveKnockerEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(
                ThePossessiveKnocker.MOD_ID,
                "textures/entity/img.png"
        );
    }

    @Override
    public ResourceLocation getAnimationResource(PossessiveKnockerEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(
                ThePossessiveKnocker.MOD_ID,
                "animations/possessive_knocker.animation.json"
        );
    }
}