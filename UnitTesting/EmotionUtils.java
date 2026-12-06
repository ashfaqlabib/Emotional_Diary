
package com.example.emotionaldiary;

public class EmotionUtils {

    public static String convertEmotion(String response) {

        if (response == null) {
            return "😐 Neutral";
        }

        String emotion = response.trim().toLowerCase();

        if (emotion.contains("happy")) {
            return "😊 Happy";
        } else if (emotion.contains("excited")) {
            return "😍 Excited";
        } else if (emotion.contains("calm")) {
            return "😌 Calm";
        } else if (emotion.contains("sad")) {
            return "😢 Sad";
        } else if (emotion.contains("angry")) {
            return "😡 Angry";
        } else if (emotion.contains("neutral")) {
            return "😐 Neutral";
        }

        return "😐 Neutral";
    }
}
