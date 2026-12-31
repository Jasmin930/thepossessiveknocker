package com.example.examplemod.dialogue;

public class KnockerDialogueOption {

    private final String text;
    private final String response;
    private final int reputationChange;

    public KnockerDialogueOption(
            String text,
            String response,
            int reputationChange
    ) {
        this.text = text;
        this.response = response;
        this.reputationChange = reputationChange;
    }

    public String getText() {
        return text;
    }

    public String getResponse() {
        return response;
    }

    public int getReputationChange() {
        return reputationChange;
    }
}