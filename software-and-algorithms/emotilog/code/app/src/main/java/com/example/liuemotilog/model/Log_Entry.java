package com.example.liuemotilog.model;

/**
 * A single logged event: emoticon type + timestamp.
 * Responsibilities:
 * - Represent one user log record
 */
public class Log_Entry {

    private final Emotion emotion;
    private final long timestampMillis;

    public Log_Entry(Emotion emotion, long timestampMillis) {
        this.emotion = emotion;
        this.timestampMillis = timestampMillis;
    }

    public Emotion getEmotion() {
        return emotion;
    }

    public long getTimestampMillis() {
        return timestampMillis;
    }
}

