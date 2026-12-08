import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InterviewPrepFindFirstOccurrenceTest {
    @Test
    void firstOfMultipleMatches() {
        assertEquals(0, InterviewPrep.findFirstOccurrence("sadbutsad", "sad"));
    }

    @Test
    void middleMatch() {
        assertEquals(2, InterviewPrep.findFirstOccurrence("hello", "ll"));
    }

    @Test
    void matchAtLastPossibleStart() {
        assertEquals(3, InterviewPrep.findFirstOccurrence("hello", "lo"));
    }

    @Test
    void entireString() {
        assertEquals(0, InterviewPrep.findFirstOccurrence("hello", "hello"));
    }

    @Test
    void noMatch() {
        assertEquals(-1, InterviewPrep.findFirstOccurrence("hello", "world"));
    }

    @Test
    void patternLongerThanText() {
        assertEquals(-1, InterviewPrep.findFirstOccurrence("ab", "abc"));
    }

    @Test
    void emptyPattern() {
        assertEquals(0, InterviewPrep.findFirstOccurrence("abc", ""));
        assertEquals(0, InterviewPrep.findFirstOccurrence("", ""));
    }

    @Test
    void emptyTextWithNonEmptyPattern() {
        assertEquals(-1, InterviewPrep.findFirstOccurrence("", "a"));
    }

    @Test
    void singleCharacterPattern() {
        assertEquals(2, InterviewPrep.findFirstOccurrence("abc", "c"));
        assertEquals(-1, InterviewPrep.findFirstOccurrence("abc", "d"));
    }

    @Test
    void overlappingCandidates() {
        assertEquals(1, InterviewPrep.findFirstOccurrence("aaaab", "aaab"));
    }

    @Test
    void partialMatchesAreNotEnough() {
        assertEquals(-1, InterviewPrep.findFirstOccurrence("aaaaa", "aaab"));
    }

    @Test
    void cannotSkipCharacters() {
        assertEquals(-1, InterviewPrep.findFirstOccurrence("axbxc", "abc"));
    }

    @Test
    void caseSensitive() {
        assertEquals(3, InterviewPrep.findFirstOccurrence("Abcabc", "abc"));
    }

    @Test
    void spacesAndPunctuationAreLiteral() {
        assertEquals(1, InterviewPrep.findFirstOccurrence("a .b", " ."));
        assertEquals(-1, InterviewPrep.findFirstOccurrence("abc", "."));
    }
}
