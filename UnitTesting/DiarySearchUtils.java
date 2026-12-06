
package com.example.emotionaldiary;

public class DiarySearchUtils {

    public static boolean matchesDiary(
            String title,
            String content,
            String query
    ) {

        if (query == null || query.trim().isEmpty()) {
            return true;
        }

        String searchText = query.trim().toLowerCase();

        String diaryTitle = title == null
                ? ""
                : title.toLowerCase();

        String diaryContent = content == null
                ? ""
                : content.toLowerCase();

        return diaryTitle.contains(searchText)
                || diaryContent.contains(searchText);
    }
}
