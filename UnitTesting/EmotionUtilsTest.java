
package com.example.emotionaldiary;

import org.junit.Test;
import static org.junit.Assert.*;

public class EmotionUtilsTest {

    @Test
    public void testHappyEmotion() {
        assertEquals("😊 Happy",
                EmotionUtils.convertEmotion("Happy"));
    }

    @Test
    public void testExcitedEmotion() {
        assertEquals("😍 Excited",
                EmotionUtils.convertEmotion("Excited"));
    }

    @Test
    public void testCalmEmotion() {
        assertEquals("😌 Calm",
                EmotionUtils.convertEmotion("Calm"));
    }

    @Test
    public void testNeutralEmotion() {
        assertEquals("😐 Neutral",
                EmotionUtils.convertEmotion("Neutral"));
    }

    @Test
    public void testSadEmotion() {
        assertEquals("😢 Sad",
                EmotionUtils.convertEmotion("Sad"));
    }

    @Test
    public void testAngryEmotion() {
        assertEquals("😡 Angry",
                EmotionUtils.convertEmotion("Angry"));
    }

    @Test
    public void testInvalidEmotion() {
        assertEquals("😐 Neutral",
                EmotionUtils.convertEmotion("Unknown"));
    }

    @Test
    public void testNullEmotion() {
        assertEquals("😐 Neutral",
                EmotionUtils.convertEmotion(null));
    }
}
