import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InterviewPrepIsPalindromeTest {
    @Test
    void oddLengthPalindrome() {
        assertTrue(InterviewPrep.isPalindrome("racecar"));
    }

    @Test
    void evenLengthPalindrome() {
        assertTrue(InterviewPrep.isPalindrome("abba"));
    }

    @Test
    void innerMismatch() {
        assertFalse(InterviewPrep.isPalindrome("abca"));
    }

    @Test
    void outerMismatch() {
        assertFalse(InterviewPrep.isPalindrome("abc"));
    }

    @Test
    void emptyString() {
        assertTrue(InterviewPrep.isPalindrome(""));
    }

    @Test
    void singleCharacter() {
        assertTrue(InterviewPrep.isPalindrome("x"));
    }

    @Test
    void twoCharacters() {
        assertTrue(InterviewPrep.isPalindrome("aa"));
        assertFalse(InterviewPrep.isPalindrome("ab"));
    }

    @Test
    void caseSensitive() {
        assertFalse(InterviewPrep.isPalindrome("Aa"));
        assertTrue(InterviewPrep.isPalindrome("AaA"));
    }

    @Test
    void repeatedCharacters() {
        assertTrue(InterviewPrep.isPalindrome("aaaaa"));
    }

    @Test
    void spacesCount() {
        assertTrue(InterviewPrep.isPalindrome("a b a"));
        assertFalse(InterviewPrep.isPalindrome(" aba"));
    }

    @Test
    void punctuationCounts() {
        assertTrue(InterviewPrep.isPalindrome("a!a"));
        assertFalse(InterviewPrep.isPalindrome("a!a?"));
    }

    @Test
    void digits() {
        assertTrue(InterviewPrep.isPalindrome("12321"));
        assertFalse(InterviewPrep.isPalindrome("1231"));
    }
}
