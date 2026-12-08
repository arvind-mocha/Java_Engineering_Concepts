import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InterviewPrepIsAnagramTest {
    @Test
    void rearrangedWord() {
        assertTrue(InterviewPrep.isAnagram("listen", "silent"));
    }

    @Test
    void repeatedLettersMatch() {
        assertTrue(InterviewPrep.isAnagram("aabb", "abab"));
    }

    @Test
    void sameLettersDifferentCounts() {
        assertFalse(InterviewPrep.isAnagram("aabb", "abbb"));
    }

    @Test
    void differentLetters() {
        assertFalse(InterviewPrep.isAnagram("rat", "car"));
    }

    @Test
    void differentLengths() {
        assertFalse(InterviewPrep.isAnagram("ab", "aab"));
        assertFalse(InterviewPrep.isAnagram("aab", "ab"));
    }

    @Test
    void bothEmpty() {
        assertTrue(InterviewPrep.isAnagram("", ""));
    }

    @Test
    void onlyOneEmpty() {
        assertFalse(InterviewPrep.isAnagram("", "a"));
        assertFalse(InterviewPrep.isAnagram("a", ""));
    }

    @Test
    void identicalStrings() {
        assertTrue(InterviewPrep.isAnagram("banana", "banana"));
    }

    @Test
    void singleCharacters() {
        assertTrue(InterviewPrep.isAnagram("a", "a"));
        assertFalse(InterviewPrep.isAnagram("a", "z"));
    }

    @Test
    void repeatedSingleLetter() {
        assertTrue(InterviewPrep.isAnagram("zzzz", "zzzz"));
        assertFalse(InterviewPrep.isAnagram("zzzz", "zzza"));
    }

    @Test
    void entireAlphabet() {
        assertTrue(InterviewPrep.isAnagram("abcdefghijklmnopqrstuvwxyz",
                "zyxwvutsrqponmlkjihgfedcba"));
    }

    @Test
    void sameCharacterSumIsNotEnough() {
        assertFalse(InterviewPrep.isAnagram("ad", "bc"));
    }
}
