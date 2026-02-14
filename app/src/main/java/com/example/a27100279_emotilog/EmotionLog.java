package com.example.a27100279_emotilog;

import java.util.Date;

public class EmotionLog
{
    String emotion;
    long timestamp;

    public EmotionLog(String emotion, long timestamp) {
        this.emotion = emotion;
        this.timestamp = timestamp;
    }

    public String getEmotion() {
        return emotion;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
