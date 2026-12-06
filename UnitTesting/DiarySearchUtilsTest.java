
package com.example.emotionaldiary;

import org.junit.Test;
import static org.junit.Assert.*;

public class DiarySearchUtilsTest {

    @Test
    public void testSearchByTitle() {
        assertTrue(
                DiarySearchUtils.matchesDiary(
                        "My School Day",
                        "I attended my classes.",
                        "School"
                )
        );
    }

    @Test
    public void testSearchByContent() {
        assertTrue(
                DiarySearchUtils.matchesDiary(
                        "My Day",
                        "Today I visited Dhaka.",
                        "Dhaka"
                )
        );
    }

    @Test
    public void testSearchCaseInsensitive() {
        assertTrue(
                DiarySearchUtils.matchesDiary(
                        "My School Day",
                        "Some content",
                        "SCHOOL"
                )
        );
    }

    @Test
    public void testSearchNoMatch() {
        assertFalse(
                DiarySearchUtils.matchesDiary(
                        "My Day",
                        "Today was good.",
                        "University"
                )
        );
    }

    @Test
    public void testEmptySearchQuery() {
        assertTrue(
                DiarySearchUtils.matchesDiary(
                        "My Day",
                        "Today was good.",
                        ""
                )
        );
    }

    @Test
    public void testNullSearchQuery() {
        assertTrue(
                DiarySearchUtils.matchesDiary(
                        "My Day",
                        "Today was good.",
                        null
                )
        );
    }
}
