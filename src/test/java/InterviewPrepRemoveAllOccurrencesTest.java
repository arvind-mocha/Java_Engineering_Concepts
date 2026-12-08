import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InterviewPrepRemoveAllOccurrencesTest {
    private void assertRemaining(Integer[] expected, int target, Integer... values) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(values));
        InterviewPrep.removeAllOccurrences(numbers, target);
        assertEquals(Arrays.asList(expected), numbers);
    }

    @Test
    void exampleList() {
        assertRemaining(new Integer[]{3, 4, 7}, 2, 3, 2, 2, 4, 2, 7);
    }

    @Test
    void emptyList() {
        assertRemaining(new Integer[]{}, 2);
    }

    @Test
    void noMatches() {
        assertRemaining(new Integer[]{1, 3, 5}, 2, 1, 3, 5);
    }

    @Test
    void allMatch() {
        assertRemaining(new Integer[]{}, 2, 2, 2, 2);
    }

    @Test
    void singleMatch() {
        assertRemaining(new Integer[]{}, 2, 2);
    }

    @Test
    void singleNonMatch() {
        assertRemaining(new Integer[]{7}, 2, 7);
    }

    @Test
    void consecutiveMatchesAtStart() {
        assertRemaining(new Integer[]{3, 4}, 2, 2, 2, 3, 4);
    }

    @Test
    void consecutiveMatchesAtEnd() {
        assertRemaining(new Integer[]{3, 4}, 2, 3, 4, 2, 2);
    }

    @Test
    void targetIsValueRatherThanIndex() {
        assertRemaining(new Integer[]{10, 20, 30}, 1, 10, 1, 20, 1, 30);
    }

    @Test
    void negativesAndZero() {
        assertRemaining(new Integer[]{0, 2, 0}, -3, -3, 0, -3, 2, 0);
        assertRemaining(new Integer[]{-3, 2}, 0, 0, -3, 0, 2);
    }

    @Test
    void preservesOtherDuplicatesAndOrder() {
        assertRemaining(new Integer[]{4, 1, 4, 1}, 2, 4, 2, 1, 4, 2, 1);
    }

    @Test
    void integerLimits() {
        assertRemaining(new Integer[]{Integer.MAX_VALUE}, Integer.MIN_VALUE,
                Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE);
    }
}
