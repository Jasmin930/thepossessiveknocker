package com.example.examplemod.dialogue;

import java.util.List;

public class KnockerDialogue {

    private final String message;
    private final List<KnockerDialogueOption> options;

    public KnockerDialogue(
            String message,
            List<KnockerDialogueOption> options
    ) {
        this.message = message;
        this.options = options;
    }

    public String getMessage() {
        return message;
    }

    public List<KnockerDialogueOption> getOptions() {
        return options;
    }
}