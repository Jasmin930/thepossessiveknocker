package com.example.examplemod.client;

import com.example.examplemod.entity.PossessiveKnockerEntity;
import com.example.examplemod.entity.PossessiveKnockerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class PossessiveKnockerRenderer
        extends GeoEntityRenderer<PossessiveKnockerEntity> {

    public PossessiveKnockerRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new PossessiveKnockerModel()
        );

        this.shadowRadius = 0.5F;
    }
}
