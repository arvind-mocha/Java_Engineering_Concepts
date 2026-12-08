import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class InterviewPrepMaxSubarraySumTest {
    private void assertMax(int expected, int[] numbers) {
        int[] original = numbers.clone();
        assertEquals(expected, InterviewPrep.maxSubarraySum(numbers));
        assertArrayEquals(original, numbers, "Input must remain unchanged");
    }

    @Test
    void exampleSubarray() {
        assertMax(6, new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4});
    }

    @Test
    void allPositive() {
        assertMax(6, new int[]{2, 3, 1});
    }

    @Test
    void allNegative() {
        assertMax(-1, new int[]{-4, -2, -7, -1});
    }

    @Test
    void largeNegativeValues() {
        assertMax(-20_000, new int[]{-30_000, -20_000, -40_000});
    }

    @Test
    void positiveSingleElement() {
        assertMax(5, new int[]{5});
    }

    @Test
    void negativeSingleElement() {
        assertMax(-5, new int[]{-5});
    }

    @Test
    void allZeros() {
        assertMax(0, new int[]{0, 0, 0});
    }

    @Test
    void bestSubarrayAtStart() {
        assertMax(9, new int[]{5, 4, -20, 1});
    }

    @Test
    void bestSubarrayAtEnd() {
        assertMax(9, new int[]{1, -20, 4, 5});
    }

    @Test
    void negativeElementCanConnectPositiveValues() {
        assertMax(9, new int[]{5, -1, 5});
    }

    @Test
    void cannotSkipElements() {
        assertMax(5, new int[]{5, -20, 5});
    }

    @Test
    void zeroIsBetterThanNegativeValues() {
        assertMax(0, new int[]{-3, 0, -2});
    }

    @Test
    void integerLimits() {
        assertMax(Integer.MIN_VALUE, new int[]{Integer.MIN_VALUE});
        assertMax(Integer.MAX_VALUE, new int[]{Integer.MAX_VALUE});
    }
}
