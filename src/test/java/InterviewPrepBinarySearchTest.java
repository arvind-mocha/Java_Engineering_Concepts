import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterviewPrepBinarySearchTest {
    private void assertFound(int[] numbers, int target) {
        int[] original = numbers.clone();
        int index = InterviewPrep.binarySearch(numbers, target);
        assertArrayEquals(original, numbers, "Input must remain unchanged");
        assertTrue(index >= 0 && index < numbers.length, "Return a valid index");
        assertEquals(target, numbers[index]);
    }

    private void assertAbsent(int[] numbers, int target) {
        int[] original = numbers.clone();
        assertEquals(-1, InterviewPrep.binarySearch(numbers, target));
        assertArrayEquals(original, numbers, "Input must remain unchanged");
    }

    @Test
    void exampleTarget() {
        assertFound(new int[]{2, 5, 8, 12, 16, 23, 38}, 16);
    }

    @Test
    void firstElement() {
        assertFound(new int[]{2, 5, 8, 12}, 2);
    }

    @Test
    void lastElement() {
        assertFound(new int[]{2, 5, 8, 12}, 12);
    }

    @Test
    void middleElement() {
        assertFound(new int[]{1, 3, 5, 7, 9}, 5);
    }

    @Test
    void missingBetweenElements() {
        assertAbsent(new int[]{2, 5, 8}, 6);
    }

    @Test
    void missingBelowMinimum() {
        assertAbsent(new int[]{2, 5, 8}, 1);
    }

    @Test
    void missingAboveMaximum() {
        assertAbsent(new int[]{2, 5, 8}, 10);
    }

    @Test
    void emptyArray() {
        assertAbsent(new int[0], 5);
    }

    @Test
    void singleElementPresent() {
        assertFound(new int[]{5}, 5);
    }

    @Test
    void singleElementAbsent() {
        assertAbsent(new int[]{5}, 4);
    }

    @Test
    void twoElements() {
        assertFound(new int[]{1, 9}, 1);
        assertFound(new int[]{1, 9}, 9);
        assertAbsent(new int[]{1, 9}, 5);
    }

    @Test
    void duplicates() {
        assertFound(new int[]{1, 3, 3, 3, 8}, 3);
        assertFound(new int[]{3, 3, 3}, 3);
        assertAbsent(new int[]{3, 3, 3}, 4);
    }

    @Test
    void negativesAndZero() {
        assertFound(new int[]{-9, -4, 0, 3, 7}, -4);
        assertFound(new int[]{-9, -4, 0, 3, 7}, 0);
    }

    @Test
    void integerLimits() {
        int[] numbers = {Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE};
        assertFound(numbers, Integer.MIN_VALUE);
        assertFound(numbers, Integer.MAX_VALUE);
        assertAbsent(numbers, 1);
    }
}
