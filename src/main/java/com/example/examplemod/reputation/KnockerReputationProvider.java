package com.example.examplemod.reputation;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class KnockerReputationProvider
        implements ICapabilityProvider, ICapabilitySerializable<CompoundTag> {

    public static final Capability<KnockerReputation> REPUTATION =
            CapabilityManager.get(new CapabilityToken<>() {});

    private final KnockerReputation reputation =
            new KnockerReputation();

    private final LazyOptional<KnockerReputation> optional =
            LazyOptional.of(() -> reputation);

    @Nonnull
    @Override
    public <T> LazyOptional<T> getCapability(
            Capability<T> cap,
            @Nullable Direction side
    ) {
        if (cap == REPUTATION) {
            return optional.cast();
        }

        return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();

        tag.putInt(
                "Reputation",
                reputation.getReputation()
        );

        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        reputation.setReputation(
                tag.getInt("Reputation")
        );
    }
}