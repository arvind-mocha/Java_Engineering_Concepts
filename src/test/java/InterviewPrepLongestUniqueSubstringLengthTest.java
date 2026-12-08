import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InterviewPrepLongestUniqueSubstringLengthTest {
    @Test
    void exampleString() {
        assertEquals(3, InterviewPrep.longestUniqueSubstringLength("abcabcbb"));
    }

    @Test
    void emptyString() {
        assertEquals(0, InterviewPrep.longestUniqueSubstringLength(""));
    }

    @Test
    void singleCharacter() {
        assertEquals(1, InterviewPrep.longestUniqueSubstringLength("a"));
    }

    @Test
    void allRepeated() {
        assertEquals(1, InterviewPrep.longestUniqueSubstringLength("bbbbb"));
    }

    @Test
    void allUnique() {
        assertEquals(6, InterviewPrep.longestUniqueSubstringLength("abcdef"));
    }

    @Test
    void substringRatherThanSubsequence() {
        assertEquals(3, InterviewPrep.longestUniqueSubstringLength("pwwkew"));
    }

    @Test
    void leftBoundaryMustNotMoveBackward() {
        assertEquals(2, InterviewPrep.longestUniqueSubstringLength("abba"));
    }

    @Test
    void duplicateRequiresShrinkingPastItsPreviousPosition() {
        assertEquals(3, InterviewPrep.longestUniqueSubstringLength("dvdf"));
    }

    @Test
    void bestWindowAtEnd() {
        assertEquals(5, InterviewPrep.longestUniqueSubstringLength("aaaaabcde"));
    }

    @Test
    void bestWindowAtStart() {
        assertEquals(5, InterviewPrep.longestUniqueSubstringLength("abcdeeeee"));
    }

    @Test
    void caseSensitive() {
        assertEquals(2, InterviewPrep.longestUniqueSubstringLength("aAa"));
    }

    @Test
    void spacesDigitsAndPunctuation() {
        assertEquals(4, InterviewPrep.longestUniqueSubstringLength("a 1!a"));
        assertEquals(1, InterviewPrep.longestUniqueSubstringLength("   "));
    }

    @Test
    void asciiBoundaryCharacters() {
        assertEquals(3, InterviewPrep.longestUniqueSubstringLength(
                new String(new char[]{0, 127, 'a', 0})));
    }
}
