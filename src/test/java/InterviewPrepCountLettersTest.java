import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class InterviewPrepCountLettersTest {
    @Test
    void banana() {
        int[] expected = new int[26];
        expected[0] = 3;
        expected[1] = 1;
        expected[13] = 2;
        assertArrayEquals(expected, InterviewPrep.countLetters("banana"));
    }

    @Test
    void emptyString() {
        assertArrayEquals(new int[26], InterviewPrep.countLetters(""));
    }

    @Test
    void firstLetter() {
        int[] expected = new int[26];
        expected[0] = 1;
        assertArrayEquals(expected, InterviewPrep.countLetters("a"));
    }

    @Test
    void lastLetter() {
        int[] expected = new int[26];
        expected[25] = 1;
        assertArrayEquals(expected, InterviewPrep.countLetters("z"));
    }

    @Test
    void repeatedLetter() {
        int[] expected = new int[26];
        expected[12] = 5;
        assertArrayEquals(expected, InterviewPrep.countLetters("mmmmm"));
    }

    @Test
    void groupedLetters() {
        int[] expected = new int[26];
        expected[0] = 2;
        expected[1] = 2;
        expected[2] = 1;
        assertArrayEquals(expected, InterviewPrep.countLetters("aabbc"));
    }

    @Test
    void nonAdjacentRepeats() {
        int[] expected = new int[26];
        expected[0] = 3;
        expected[1] = 2;
        assertArrayEquals(expected, InterviewPrep.countLetters("ababa"));
    }

    @Test
    void entireAlphabet() {
        int[] expected = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
        assertArrayEquals(expected, InterviewPrep.countLetters("abcdefghijklmnopqrstuvwxyz"));
    }

    @Test
    void orderDoesNotAffectCounts() {
        int[] expected = new int[26];
        expected[0] = 2;
        expected[25] = 2;
        assertArrayEquals(expected, InterviewPrep.countLetters("zaza"));
        assertArrayEquals(expected, InterviewPrep.countLetters("aazz"));
    }

    @Test
    void independentResultsAcrossCalls() {
        int[] first = InterviewPrep.countLetters("a");
        int[] second = InterviewPrep.countLetters("b");
        int[] expectedFirst = new int[26];
        expectedFirst[0] = 1;
        int[] expectedSecond = new int[26];
        expectedSecond[1] = 1;
        assertArrayEquals(expectedFirst, first);
        assertArrayEquals(expectedSecond, second);
        assertNotSame(first, second, "Return a fresh count array on each call");
    }
}
