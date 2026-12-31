package com.example.examplemod.reputation;

import com.example.examplemod.entity.PossessiveKnockerEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class KnockerReputationManager {
    private static final String REPUTATION_KEY = "KnockerReputation";
    private static final String PROFILE_KEY = "KnockerRelationshipProfile";

    private KnockerReputationManager() { }

    public static int getReputation(Player player) { return getProfile(player).getReputation(); }
    public static KnockerReputation getProfile(Player player) {
        KnockerReputation profile = new KnockerReputation();
        if (player == null) return profile;
        CompoundTag data = player.getPersistentData();
        if (data.contains(PROFILE_KEY)) profile.load(data.getCompound(PROFILE_KEY));
        else profile.setReputation(data.getInt(REPUTATION_KEY));
        profile.tick(player.level().getGameTime());
        save(player, profile);
        return profile;
    }

    private static void save(Player player, KnockerReputation profile) {
        if (player == null) return;
        player.getPersistentData().put(PROFILE_KEY, profile.save());
        player.getPersistentData().putInt(REPUTATION_KEY, profile.getReputation());
    }

    public static void setReputation(Player player, int value) {
        if (player == null) return;
        KnockerReputation profile = getProfile(player);
        profile.setReputation(value);
        save(player, profile);
    }

    public static void changeReputation(Player player, int amount) {
        if (player == null || amount == 0) return;
        KnockerReputation profile = getProfile(player);
        profile.changeTrust(amount);
        profile.changeAttachment(amount > 0 ? amount / 2 : amount / 3);
        if (amount > 0) { profile.recordKindness(amount); profile.changeFear(-1); }
        else { profile.recordHarm(-amount); profile.changeFear(Math.min(5, -amount)); }
        save(player, profile);
    }

    public static void recordGift(Player player, int value) {
        if (player == null || value <= 0) return;
        KnockerReputation profile = getProfile(player);
        profile.changeTrust(Math.max(1, value / 2));
        profile.changeAttachment(Math.max(1, value));
        profile.recordKindness(value);
        save(player, profile);
    }

    public static void recordThreat(Player player, int severity) {
        if (player == null || severity <= 0) return;
        KnockerReputation profile = getProfile(player);
        profile.changeFear(severity);
        profile.changeTrust(-Math.max(1, severity / 3));
        profile.recordHarm(severity);
        save(player, profile);
    }

    public static void recordAttack(Player player, int severity) {
        if (player == null || severity <= 0) return;
        KnockerReputation profile = getProfile(player);
        profile.changeTrust(-severity);
        profile.changeAttachment(-Math.max(1, severity / 2));
        profile.changeFear(Math.max(1, severity / 2));
        profile.recordHarm(severity);
        save(player, profile);
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        Player oldPlayer = event.getOriginal();
        Player newPlayer = event.getEntity();
        if (event.isWasDeath() && oldPlayer.getLastDamageSource() != null
                && oldPlayer.getLastDamageSource().getEntity() instanceof PossessiveKnockerEntity) {
            setReputation(newPlayer, 0);
            return;
        }
        newPlayer.getPersistentData().put(PROFILE_KEY,
                oldPlayer.getPersistentData().getCompound(PROFILE_KEY).copy());
        newPlayer.getPersistentData().putInt(REPUTATION_KEY, getReputation(oldPlayer));
    }
}
