
package com.example.emotionaldiary;

import org.junit.Test;
import static org.junit.Assert.*;

public class DiaryValidatorTest {

    @Test
    public void testValidDiaryInput() {
        assertTrue(
                DiaryValidator.isValidDiary(
                        "My Day",
                        "Today was a good day."
                )
        );
    }

    @Test
    public void testEmptyTitle() {
        assertFalse(
                DiaryValidator.isValidDiary(
                        "",
                        "Diary content"
                )
        );
    }

    @Test
    public void testEmptyContent() {
        assertFalse(
                DiaryValidator.isValidDiary(
                        "My Day",
                        ""
                )
        );
    }

    @Test
    public void testBothFieldsEmpty() {
        assertFalse(
                DiaryValidator.isValidDiary("", "")
        );
    }

    @Test
    public void testWhitespaceOnlyInput() {
        assertFalse(
                DiaryValidator.isValidDiary(
                        "   ",
                        "   "
                )
        );
    }

    @Test
    public void testNullInput() {
        assertFalse(
                DiaryValidator.isValidDiary(null, null)
        );
    }
}
