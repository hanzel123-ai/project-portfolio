package com.example.liuemotilog.model;

/**
 * Enum representing preset emoticon buttons.
 * Responsibilities:
 * - Store label and emoji for each emoticon type
 */
public enum Emotion {
    Happy("Happy", "😊"),
    Sad("Sad", "😢"),
    Grateful("Grateful", "🙏"),
    Angry("Angry", "😠"),
    Excited("Excited", "🤩"),
    Tired("Tired", "😴");

    private final String label;
    private final String emoji;

    Emotion(String label, String emoji) {
        this.label = label;
        this.emoji = emoji;
    }

    public String getLabel() {
        return label;
    }

    public String getEmoji() {
        return emoji;
    }

    public String getDisplayText() {
        return emoji + " " + label;
    }
}

