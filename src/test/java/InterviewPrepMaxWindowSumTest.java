import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class InterviewPrepMaxWindowSumTest {
    private void assertMax(int expected, int[] numbers, int k) {
        int[] original = numbers.clone();
        assertEquals(expected, InterviewPrep.maxWindowSum(numbers, k));
        assertArrayEquals(original, numbers, "Input must remain unchanged");
    }

    @Test
    void exampleWindow() {
        assertMax(9, new int[]{2, 1, 5, 1, 3, 2}, 3);
    }

    @Test
    void bestWindowAtStart() {
        assertMax(17, new int[]{9, 8, 1, 2}, 2);
    }

    @Test
    void bestWindowAtEnd() {
        assertMax(17, new int[]{1, 2, 8, 9}, 2);
    }

    @Test
    void allNegative() {
        assertMax(-6, new int[]{-4, -2, -7, -1}, 2);
    }

    @Test
    void windowSumBelowMinusTenThousand() {
        assertMax(-50_000, new int[]{-20_000, -30_000}, 2);
    }

    @Test
    void mixedSigns() {
        assertMax(8, new int[]{-2, 5, -1, 4, -3}, 3);
    }

    @Test
    void singleElementWindow() {
        assertMax(7, new int[]{4, 2, 7}, 1);
    }

    @Test
    void negativeSingleElementWindows() {
        assertMax(-1, new int[]{-5, -1, -3}, 1);
    }

    @Test
    void entireArrayWindow() {
        assertMax(13, new int[]{4, 2, 7}, 3);
    }

    @Test
    void singleElementArray() {
        assertMax(-5, new int[]{-5}, 1);
    }

    @Test
    void allZeros() {
        assertMax(0, new int[]{0, 0, 0, 0}, 2);
    }

    @Test
    void equalBestWindows() {
        assertMax(5, new int[]{2, 3, 2, 3}, 2);
    }

    @Test
    void mustUseConsecutiveElements() {
        assertMax(1, new int[]{10, -9, 10}, 2);
    }
}
