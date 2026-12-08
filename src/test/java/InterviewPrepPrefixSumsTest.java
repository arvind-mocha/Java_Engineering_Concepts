import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterviewPrepPrefixSumsTest {
    private void assertPrefix(int[] expected, int[] numbers) {
        int[] original = numbers.clone();
        int[] result = InterviewPrep.buildPrefixSums(numbers);
        assertArrayEquals(expected, result);
        assertArrayEquals(original, numbers, "Input must remain unchanged");
        assertNotSame(numbers, result, "Return a new array");
    }

    @Test
    void positiveValues() {
        assertPrefix(new int[]{0, 2, 6, 7, 12}, new int[]{2, 4, 1, 5});
    }

    @Test
    void emptyArray() {
        assertPrefix(new int[]{0}, new int[0]);
    }

    @Test
    void singleElement() {
        assertPrefix(new int[]{0, 7}, new int[]{7});
    }

    @Test
    void negativeSingleElement() {
        assertPrefix(new int[]{0, -7}, new int[]{-7});
    }

    @Test
    void mixedSigns() {
        assertPrefix(new int[]{0, 3, 1, 5}, new int[]{3, -2, 4});
    }

    @Test
    void allNegative() {
        assertPrefix(new int[]{0, -3, -8, -10}, new int[]{-3, -5, -2});
    }

    @Test
    void zeros() {
        assertPrefix(new int[]{0, 0, 0, 0}, new int[]{0, 0, 0});
    }

    @Test
    void repeatedValues() {
        assertPrefix(new int[]{0, 2, 4, 6}, new int[]{2, 2, 2});
    }

    @Test
    void cancellingValues() {
        assertPrefix(new int[]{0, 5, 0, 5, 0}, new int[]{5, -5, 5, -5});
    }

    @Test
    void integerLimits() {
        assertPrefix(new int[]{0, Integer.MAX_VALUE}, new int[]{Integer.MAX_VALUE});
        assertPrefix(new int[]{0, Integer.MIN_VALUE}, new int[]{Integer.MIN_VALUE});
    }

    @Test
    void supportsInclusiveRangeSums() {
        int[] prefix = InterviewPrep.buildPrefixSums(new int[]{2, 4, 1, 5});
        assertEquals(10, prefix[4] - prefix[1]); // indices 1..3
        assertEquals(12, prefix[4] - prefix[0]); // whole array
        assertEquals(1, prefix[3] - prefix[2]); // index 2 only
        assertEquals(2, prefix[1] - prefix[0]); // first element
    }
}
