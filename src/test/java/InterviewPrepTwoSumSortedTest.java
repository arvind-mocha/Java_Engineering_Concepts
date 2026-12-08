import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterviewPrepTwoSumSortedTest {
    private void assertPair(int[] numbers, int target) {
        int[] original = numbers.clone();
        int[] result = InterviewPrep.twoSumSorted(numbers, target);
        assertArrayEquals(original, numbers, "Input must remain unchanged");
        assertNotNull(result);
        assertEquals(2, result.length);
        assertTrue(result[0] >= 0 && result[0] < result[1] && result[1] < numbers.length,
                "Return two valid indices in increasing order");
        assertEquals(target, numbers[result[0]] + numbers[result[1]]);
    }

    private void assertNoPair(int[] numbers, int target) {
        int[] original = numbers.clone();
        assertArrayEquals(new int[0], InterviewPrep.twoSumSorted(numbers, target));
        assertArrayEquals(original, numbers, "Input must remain unchanged");
    }

    @Test
    void examplePair() {
        assertPair(new int[]{2, 7, 11, 15}, 9);
    }

    @Test
    void interiorPair() {
        assertPair(new int[]{1, 2, 4, 6, 10}, 8);
    }

    @Test
    void oppositeEnds() {
        assertPair(new int[]{1, 4, 8, 12}, 13);
    }

    @Test
    void equalValuesAtDifferentIndices() {
        assertPair(new int[]{3, 3}, 6);
    }

    @Test
    void multipleValidPairs() {
        assertPair(new int[]{1, 2, 3, 4, 5}, 6);
    }

    @Test
    void negativeValues() {
        assertPair(new int[]{-9, -6, -4, -1}, -10);
    }

    @Test
    void mixedSigns() {
        assertPair(new int[]{-5, -2, 0, 3, 8}, 1);
    }

    @Test
    void twoZeros() {
        assertPair(new int[]{0, 0}, 0);
    }

    @Test
    void noMatchingSum() {
        assertNoPair(new int[]{1, 2, 3}, 7);
    }

    @Test
    void cannotReuseSameIndex() {
        assertNoPair(new int[]{1, 3, 7}, 6);
    }

    @Test
    void emptyArray() {
        assertNoPair(new int[0], 0);
    }

    @Test
    void singleElement() {
        assertNoPair(new int[]{3}, 6);
    }
}
