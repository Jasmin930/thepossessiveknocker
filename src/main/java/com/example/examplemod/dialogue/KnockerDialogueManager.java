package com.example.examplemod.dialogue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import com.example.examplemod.reputation.KnockerReputation;

public class KnockerDialogueManager {

    private static final Random RANDOM = new Random();

    private static final List<String> RECENT_LINES =
            new ArrayList<>();

    private static final int MAX_RECENT_LINES = 8;

    private KnockerDialogueManager() {
    }

    /** Selects a line from authored dialogue based on the full relationship profile. */
    public static String getPersonalizedGreeting(KnockerReputation profile, int bond) {
        if (profile == null) return getGreeting(bond);
        if (profile.getFear() >= 70) return randomLine(List.of(
                "Don't come closer. I remember what you did.",
                "You came back... keep your hands where I can see them.",
                "I can hear you. Stay there."
        ));
        if (profile.getRecentHarm() >= 15) return randomLine(List.of(
                "You expect me to forget that so quickly?",
                "I remember your hands. Do you remember what they did?",
                "We were getting along. Then you hurt me."
        ));
        if (profile.getAttachment() >= 65 && profile.getTrust() >= 55) return randomLine(List.of(
                "There you are. I saved something to tell you.",
                "I knew you'd come back. The house feels wrong without you.",
                "Stay a little. I have been keeping watch for you."
        ));
        if (profile.getTrust() >= 45 && profile.getAttachment() < 25) return randomLine(List.of(
                "I trust you with this. Don't make me regret it.",
                "You have been fair to me. I noticed.",
                "I can rely on you. That is... new."
        ));
        return getGreeting(bond);
    }

    /*
     * =========================================================
     * СЛУЧАЙНЫЕ РЕПЛИКИ
     * =========================================================
     */

    private static String randomLine(List<String> lines) {

        if (lines == null || lines.isEmpty()) {
            return "...";
        }

        List<String> available =
                new ArrayList<>(lines);

        /*
         * Не повторяем последние реплики.
         */

        available.removeAll(RECENT_LINES);

        /*
         * Если все варианты уже были использованы,
         * начинаем выбирать снова.
         */

        if (available.isEmpty()) {
            available = new ArrayList<>(lines);
        }

        String selected =
                available.get(
                        RANDOM.nextInt(
                                available.size()
                        )
                );

        RECENT_LINES.add(selected);

        if (RECENT_LINES.size() > MAX_RECENT_LINES) {
            RECENT_LINES.remove(0);
        }

        return selected;
    }

    /*
     * =========================================================
     * ПРИВЕТСТВИЕ
     * =========================================================
     */

    public static String getGreeting(int reputation) {

        /*
         * 100
         */

        if (reputation >= 100) {

            return randomLine(List.of(

                    "There you are.",
                    "I knew you would come back.",
                    "You don't have to look for me anymore.",
                    "I always know when you're nearby.",
                    "I was waiting for you.",
                    "You came back. Good."

            ));
        }

        /*
         * 80+
         */

        if (reputation >= 80) {

            return randomLine(List.of(

                    "You're back.",
                    "I was wondering where you went.",
                    "I noticed you were gone.",
                    "Stay close. It's safer that way.",
                    "I kept an eye on things while you were gone.",
                    "I was beginning to think you'd forgotten me."

            ));
        }

        /*
         * 60+
         */

        if (reputation >= 60) {

            return randomLine(List.of(

                    "You came back.",
                    "I knew you would.",
                    "It's quieter when you're around.",
                    "Do you need something?",
                    "I was waiting for you.",
                    "I'm glad you're here."

            ));
        }

        /*
         * 40+
         */

        if (reputation >= 40) {

            return randomLine(List.of(

                    "You're still here.",
                    "Do you need something?",
                    "I suppose I can stay for a while.",
                    "I don't mind your company anymore.",
                    "You came back.",
                    "I suppose I can help."

            ));
        }

        /*
         * 0-39
         */

        return randomLine(List.of(

                "What do you want?",
                "Why are you here?",
                "Go away.",
                "I don't trust you.",
                "What are you looking at?",
                "You should leave me alone.",
                "I don't know you."

        ));
    }

    /*
     * =========================================================
     * РЕАКЦИЯ НА УДАР
     * =========================================================
     *
     * Ниже 40:
     * Knocker действительно становится враждебным.
     *
     * 40+:
     * он прощает игрока.
     */

    public static String getHurtResponse(int reputation) {

        /*
         * 100
         */

        if (reputation >= 100) {

            return randomLine(List.of(

                    "...That hurt.",
                    "Even after that, I could never hate you.",
                    "You hurt me... but I know you.",
                    "It's alright. I forgive you.",
                    "I don't think you could ever make me leave.",
                    "If you wanted me gone, you wouldn't have come back."

            ));
        }

        /*
         * 80+
         */

        if (reputation >= 80) {

            return randomLine(List.of(

                    "That hurt... I know you didn't mean it.",
                    "You can hurt me. Just don't leave.",
                    "I'm not angry with you.",
                    "I know you better than that.",
                    "It's alright. I won't hold it against you.",
                    "Please don't do that again."

            ));
        }

        /*
         * 60+
         */

        if (reputation >= 60) {

            return randomLine(List.of(

                    "That was painful... but I forgive you.",
                    "I know you didn't mean to hurt me.",
                    "You could never make me hate you.",
                    "That hurt... but I'll let it go.",
                    "It's okay. Just don't do it again.",
                    "I don't want to fight you."

            ));
        }

        /*
         * 40+
         */

        if (reputation >= 40) {

            return randomLine(List.of(

                    "That hurt... but I'll forgive you.",
                    "Please don't do that again.",
                    "I know you didn't mean it... probably.",
                    "I still trust you. A little.",
                    "That was unnecessary.",
                    "I'm giving you another chance."

            ));
        }

        /*
         * 0-39
         */

        return randomLine(List.of(

                "You attacked me.",
                "Don't touch me again.",
                "You should not have done that.",
                "I'll make you regret that.",
                "You want a fight?",
                "Back away from me.",
                "Try that again and see what happens."

        ));
    }

    /*
     * =========================================================
     * ВОСПОМИНАНИЯ
     * =========================================================
     *
     * Это основной диалог для:
     *
     * "Ask about his past"
     * "Ask what he remembers"
     *
     * Чем выше репутация, тем более личными
     * становятся воспоминания.
     */

    public static String getPastResponse(int reputation) {

        /*
         * 100
         *
         * Самая личная ветка.
         */

        if (reputation >= 100) {

            return randomLine(List.of(

                    "I remember you.\n\n" +
                            "Not from before.\n" +
                            "I know that doesn't make sense.\n\n" +
                            "But sometimes, when I look at you...\n\n" +
                            "I feel like I've already watched you leave once.\n\n" +
                            "Please don't make me remember what happened next.",

                    "There is a house I remember.\n\n" +
                            "A small one.\n" +
                            "Warm light in the windows.\n\n" +
                            "Someone used to leave the door unlocked for me.\n\n" +
                            "I don't remember their face anymore.\n\n" +
                            "But I remember waiting for them.",

                    "I think I used to be afraid of being alone.\n\n" +
                            "Now I'm afraid of something else.\n\n" +
                            "Being forgotten.\n\n" +
                            "That's why I remember you.\n\n" +
                            "Even when I don't remember why."

            ));
        }

        /*
         * 80+
         */

        if (reputation >= 80) {

            return randomLine(List.of(

                    "You really want to know?\n\n" +
                            "I remember a house.\n" +
                            "Not this one. Another one.\n\n" +
                            "There was a door.\n\n" +
                            "I used to wait beside it whenever it rained.\n\n" +
                            "Someone was supposed to come back.\n\n" +
                            "They never did.\n\n" +
                            "I kept waiting anyway.",

                    "I remember being afraid of the dark.\n\n" +
                            "There was someone who used to leave the light on for me.\n\n" +
                            "I don't remember their face anymore.\n\n" +
                            "But I remember the light.\n\n" +
                            "That's the part that hurts.",

                    "Sometimes I remember a voice.\n\n" +
                            "I can't remember the words.\n\n" +
                            "Only the way it sounded.\n\n" +
                            "I think I miss it.\n\n" +
                            "Or maybe I miss the person who used to speak."

            ));
        }

        /*
         * 60+
         */

        if (reputation >= 60) {

            return randomLine(List.of(

                    "I remember a door.\n\n" +
                            "I don't know where it led anymore.\n\n" +
                            "But I remember knocking on it.\n\n" +
                            "Three times.\n\n" +
                            "Always three times.",

                    "I remember waiting.\n\n" +
                            "That's the clearest thing.\n\n" +
                            "Waiting by a window.\n" +
                            "Waiting beside a door.\n" +
                            "Waiting for footsteps.\n\n" +
                            "They never came.",

                    "There used to be someone who talked to me.\n\n" +
                            "I don't remember their name.\n\n" +
                            "Sometimes I think I do.\n\n" +
                            "Then I wake up and it's gone again."

            ));
        }

        /*
         * 40+
         */

        if (reputation >= 40) {

            return randomLine(List.of(

                    "I remember a house.\n\n" +
                            "I think it was mine.\n\n" +
                            "There was a door.\n" +
                            "And someone waiting behind it.",

                    "I remember being somewhere warm.\n\n" +
                            "Then I remember the cold.\n\n" +
                            "Everything after that is blurry.",

                    "I don't remember much.\n\n" +
                            "But I remember footsteps.\n\n" +
                            "Someone was always walking away from me.",

                    "Sometimes I remember things that aren't really memories.\n\n" +
                            "A window.\n" +
                            "A light.\n" +
                            "A voice.\n\n" +
                            "Then nothing."

            ));
        }

        /*
         * 0-39
         */

        return randomLine(List.of(

                "I don't know you well enough to tell you that.",
                "Why should I tell you?",
                "There isn't anything worth remembering.",
                "My past is none of your business.",
                "I don't like talking about it.",
                "Some things are better left forgotten."

        ));
    }

    /*
     * =========================================================
     * ПОМОЩЬ
     * =========================================================
     */

    public static String getHelpResponse(int reputation) {

        if (reputation >= 100) {

            return randomLine(List.of(

                    "Of course I'll help you.",
                    "You don't even have to ask twice.",
                    "Stay behind me. I'll deal with it.",
                    "If something comes for you, it'll have to get through me first.",
                    "I won't let anything happen to you."

            ));
        }

        if (reputation >= 80) {

            return randomLine(List.of(

                    "Alright. Stay close to me.",
                    "I'll help. Just don't wander off.",
                    "I can handle it.",
                    "If something happens, call for me.",
                    "I'll stay nearby."

            ));
        }

        if (reputation >= 60) {

            return randomLine(List.of(

                    "Fine. I'll help you.",
                    "I suppose I can do that.",
                    "Stay close.",
                    "I'll come if you call.",
                    "You don't have to deal with everything alone."

            ));
        }

        return randomLine(List.of(

                "I'll help. Don't make me regret it.",
                "Fine. But stay where I can see you.",
                "I can help a little.",
                "Alright. I'll stay nearby."

        ));
    }

    /*
     * =========================================================
     * ЕДА
     * =========================================================
     */

    public static String getFoodResponse(int reputation) {

        if (reputation >= 100) {

            return randomLine(List.of(

                    "You brought this for me?\n\nThank you.",
                    "You remembered what I like.",
                    "I didn't expect you to do that.",
                    "I'll keep it.\n\nI don't want to waste something you gave me.",
                    "You really are strange.\n\nIn a good way."

            ));
        }

        if (reputation >= 80) {

            return randomLine(List.of(

                    "For me?\n\nThank you.",
                    "You didn't have to do that.",
                    "I'll take it.\n\nThank you.",
                    "I appreciate that.",
                    "You keep surprising me."

            ));
        }

        if (reputation >= 60) {

            return randomLine(List.of(

                    "Thanks.",
                    "You can spare some for me?",
                    "I appreciate it.",
                    "I'll remember that.",
                    "That's kind of you."

            ));
        }

        return randomLine(List.of(

                "Food?\n\nFor me?",
                "I suppose I'll take it.",
                "Thanks.",
                "You didn't have to.",
                "Alright. Thank you."

        ));
    }

    /*
     * =========================================================
     * ОРУЖИЕ
     * =========================================================
     */

    public static String getWeaponResponse(int reputation) {

        if (reputation >= 100) {

            return randomLine(List.of(

                    "You trust me with this?",
                    "I'll keep it safe.",
                    "I won't use it against you.",
                    "You gave me a weapon.\n\nI won't forget that.",
                    "If I need to protect you, I'll be ready."

            ));
        }

        if (reputation >= 80) {

            return randomLine(List.of(

                    "A weapon?\n\nYou trust me that much?",
                    "I'll make good use of it.",
                    "I'll keep this with me.",
                    "Thank you.\n\nI'll use it if I need to protect you.",
                    "I'll take it."

            ));
        }

        if (reputation >= 60) {

            return randomLine(List.of(

                    "You want me to have this?",
                    "Alright. I'll take it.",
                    "This might actually be useful.",
                    "I'll keep it.",
                    "Thanks. I can use this."

            ));
        }

        return randomLine(List.of(

                "You're giving me a weapon?",
                "Interesting.",
                "I suppose I can use this.",
                "Alright. I'll take it.",
                "You trust me with that?"

        ));
    }

    /*
     * =========================================================
     * КРАЖА
     * =========================================================
     */

    public static String getStealResponse(int reputation) {

        if (reputation >= 100) {

            return randomLine(List.of(

                    "I borrowed something from your chest.\n\n" +
                            "I was going to return it before you noticed.",

                    "I took something.\n\n" +
                            "Don't worry. I kept it safe.",

                    "I was looking through your things.\n\n" +
                            "I hope you don't mind.",

                    "I found something interesting.\n\n" +
                            "I thought you might need it later."

            ));
        }

        if (reputation >= 80) {

            return randomLine(List.of(

                    "I borrowed something.\n\n" +
                            "I'll bring it back.",

                    "I found something interesting in your chest.",

                    "I took this.\n\n" +
                            "Don't look at me like that.",

                    "I was looking through your things.\n\n" +
                            "I didn't take much."

            ));
        }

        if (reputation >= 60) {

            return randomLine(List.of(

                    "I took something.\n\n" +
                            "I'll give it back eventually.",

                    "There was something useful inside.",

                    "I borrowed this.\n\n" +
                            "Don't worry about it.",

                    "I found something you might need later."

            ));
        }

        return randomLine(List.of(

                "I found something.",
                "There was something useful in that chest.",
                "I took something.",
                "Don't ask.",
                "You had too much stuff anyway."

        ));
    }

    /*
     * =========================================================
     * ДОПОЛНИТЕЛЬНЫЕ ФРАЗЫ ДЛЯ СЦЕН
     * =========================================================
     */

    public static String getDeepMemoryResponse(int reputation) {

        if (reputation >= 100) {

            return randomLine(List.of(

                    "Do you know what I remember most?\n\n" +
                            "The knocking.\n\n" +
                            "Three times.\n\n" +
                            "Every night.\n\n" +
                            "I never knew who was on the other side.",

                    "Sometimes I think the door was never meant to open.\n\n" +
                            "Maybe I was supposed to stay outside forever.",

                    "I remember opening the door once.\n\n" +
                            "There was nothing there.\n\n" +
                            "Just darkness.\n\n" +
                            "And footsteps behind me."

            ));
        }

        if (reputation >= 80) {

            return randomLine(List.of(

                    "I remember the knocking.\n\n" +
                            "Three times.\n\n" +
                            "Always three times.",

                    "I remember opening a door.\n\n" +
                            "I wish I hadn't.",

                    "There was someone outside.\n\n" +
                            "Or at least... I think there was."

            ));
        }

        if (reputation >= 60) {

            return randomLine(List.of(

                    "I remember someone knocking.\n\n" +
                            "I don't know who it was.",

                    "There was always a sound at the door.\n\n" +
                            "I never answered.",

                    "Sometimes I still hear it."

            ));
        }

        return randomLine(List.of(

                "I don't remember enough yet.",
                "Maybe I'll tell you another time.",
                "Not yet.",
                "I don't think I'm ready to remember that."

        ));
    }

    /*
     * =========================================================
     * ТЕКСТ ЗАПИСОК
     * =========================================================
     */

    public static String getNoteText(int noteNumber) {

        return switch (noteNumber) {

            case 1 ->
                    "I don't remember the first thing I lost.\n\n" +
                            "Maybe it was my home.\n" +
                            "Maybe it was someone.\n\n" +
                            "I only remember being alone.";

            case 2 ->
                    "There used to be a place I called home.\n\n" +
                            "I remember the door.\n" +
                            "I remember the light.\n\n" +
                            "I don't remember who was behind it.";

            case 3 ->
                    "People used to tell me to leave.\n\n" +
                            "So I did.\n\n" +
                            "I kept walking until there was nowhere left to go.";

            case 4 ->
                    "I learned something while I was alone.\n\n" +
                            "People disappear.\n" +
                            "Places disappear.\n" +
                            "Memories disappear.\n\n" +
                            "I don't want that to happen again.";

            case 5 ->
                    "Sometimes I remember a voice.\n\n" +
                            "I can't remember the words.\n\n" +
                            "Only the way it sounded.\n\n" +
                            "I think I miss it.";

            case 6 ->
                    "I don't like empty houses.\n\n" +
                            "They remind me of something.\n\n" +
                            "Something I don't want to remember.";

            case 7 ->
                    "I used to think being alone was safe.\n\n" +
                            "I was wrong.";

            default ->
                    "I don't know why I'm writing this.\n\n" +
                            "Maybe I'm afraid I'll forget.";
        };
    }
}
