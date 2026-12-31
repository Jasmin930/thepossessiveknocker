package com.example.examplemod.reputation;

import net.minecraft.nbt.CompoundTag;

/** Persistent, multi-axis relationship state for one player. */
public class KnockerReputation {
    public static final int MIN_REPUTATION = 0;
    public static final int MAX_REPUTATION = 100;
    private static final long MEMORY_DECAY_INTERVAL = 20L * 60L * 30L;

    private int trust;
    private int attachment;
    private int fear;
    private int recentKindness;
    private int recentHarm;
    private long lastDecayTime;

    public int getReputation() {
        return clamp((trust * 40 + attachment * 35 + (100 - fear) * 25) / 100);
    }

    public void setReputation(int value) {
        int bounded = clamp(value);
        trust = bounded;
        attachment = bounded;
        fear = 100 - bounded;
    }

    public void changeTrust(int amount) { trust = clamp(trust + amount); }
    public void changeAttachment(int amount) { attachment = clamp(attachment + amount); }
    public void changeFear(int amount) { fear = clamp(fear + amount); }
    public void recordKindness(int amount) { recentKindness = clamp(recentKindness + Math.max(0, amount)); }
    public void recordHarm(int amount) { recentHarm = clamp(recentHarm + Math.max(0, amount)); }
    public int getTrust() { return trust; }
    public int getAttachment() { return attachment; }
    public int getFear() { return fear; }
    public int getRecentKindness() { return recentKindness; }
    public int getRecentHarm() { return recentHarm; }

    public String getRelationshipStage() {
        int score = getReputation();
        if (fear >= 70) return "Afraid";
        if (score >= 85 && attachment >= 60) return "Devoted";
        if (score >= 65) return "Attached";
        if (score >= 40) return "Wary";
        if (score >= 20) return "Suspicious";
        return "Hostile";
    }

    public void tick(long gameTime) {
        if (lastDecayTime == 0L) { lastDecayTime = gameTime; return; }
        if (gameTime < lastDecayTime) { lastDecayTime = gameTime; return; }
        long intervals = (gameTime - lastDecayTime) / MEMORY_DECAY_INTERVAL;
        if (intervals <= 0) return;
        int decay = (int) Math.min(20, intervals);
        recentKindness = Math.max(0, recentKindness - decay);
        recentHarm = Math.max(0, recentHarm - decay);
        // Old impressions fade gradually; core trust and attachment remain persistent.
        fear = Math.max(0, fear - (int) (intervals / 2));
        lastDecayTime += intervals * MEMORY_DECAY_INTERVAL;
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Trust", trust); tag.putInt("Attachment", attachment); tag.putInt("Fear", fear);
        tag.putInt("RecentKindness", recentKindness); tag.putInt("RecentHarm", recentHarm);
        tag.putLong("LastDecayTime", lastDecayTime);
        return tag;
    }

    public void load(CompoundTag tag) {
        trust = clamp(tag.getInt("Trust")); attachment = clamp(tag.getInt("Attachment")); fear = clamp(tag.getInt("Fear"));
        recentKindness = clamp(tag.getInt("RecentKindness")); recentHarm = clamp(tag.getInt("RecentHarm"));
        lastDecayTime = tag.getLong("LastDecayTime");
        if (!tag.contains("Trust")) setReputation(tag.getInt("Reputation"));
    }

    public void increase(int amount) { changeTrust(amount); recordKindness(amount); }
    public void decrease(int amount) { changeTrust(-amount); recordHarm(amount); }
    private static int clamp(int value) { return Math.max(MIN_REPUTATION, Math.min(MAX_REPUTATION, value)); }
}
