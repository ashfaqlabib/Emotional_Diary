public class DiaryValidator {
}

package com.example.emotionaldiary;

public class DiaryValidator {

    public static boolean isValidDiary(String title, String content) {

        return title != null
                && content != null
                && !title.trim().isEmpty()
                && !content.trim().isEmpty();
    }
}
