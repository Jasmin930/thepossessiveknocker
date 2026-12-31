package com.example.examplemod;

import net.minecraftforge.common.ForgeConfigSpec;

public final class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    private static final ForgeConfigSpec.BooleanValue AI_ENABLED;
    private static final ForgeConfigSpec.ConfigValue<String> AI_ENDPOINT;
    private static final ForgeConfigSpec.ConfigValue<String> AI_MODEL;
    public static final ForgeConfigSpec SPEC;
    public static boolean enableKnocker = true;
    public static double knockerHealth = 20.0D;
    static {
        BUILDER.push("ai");
        AI_ENABLED = BUILDER.comment("Enable local Ollama dialogue.").define("enabled", true);
        AI_ENDPOINT = BUILDER.comment("Local Ollama chat endpoint.").define("endpoint", "http://127.0.0.1:11434/api/chat");
        AI_MODEL = BUILDER.comment("Installed Ollama model tag.").define("model", "qwen2.5:1.5b");
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
    private Config() { }
    public static boolean isAiEnabled() { return AI_ENABLED.get(); }
    public static String getAiEndpoint() {
        String endpoint = AI_ENDPOINT.get().trim();
        return endpoint.isEmpty()
                ? "http://127.0.0.1:11434/api/chat"
                : endpoint;
    }
    public static String getAiModel() {
        String model = AI_MODEL.get().trim();
        return model.isEmpty() ? "qwen2.5:1.5b" : model;
    }
}
