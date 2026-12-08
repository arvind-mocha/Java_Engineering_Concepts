import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class InterviewPrepSelectionSortTest {
    private void assertSorted(int[] expected, int[] numbers) {
        InterviewPrep.selectionSort(numbers);
        assertArrayEquals(expected, numbers);
    }

    @Test
    void exampleArray() {
        assertSorted(new int[]{1, 2, 3, 4, 5}, new int[]{4, 2, 5, 1, 3});
    }

    @Test
    void emptyArray() {
        assertSorted(new int[0], new int[0]);
    }

    @Test
    void singleElement() {
        assertSorted(new int[]{5}, new int[]{5});
    }

    @Test
    void twoElements() {
        assertSorted(new int[]{1, 2}, new int[]{2, 1});
    }

    @Test
    void alreadySorted() {
        assertSorted(new int[]{1, 2, 3, 4}, new int[]{1, 2, 3, 4});
    }

    @Test
    void reverseSorted() {
        assertSorted(new int[]{1, 2, 3, 4}, new int[]{4, 3, 2, 1});
    }

    @Test
    void duplicates() {
        assertSorted(new int[]{1, 2, 3, 3}, new int[]{3, 1, 3, 2});
    }

    @Test
    void allEqual() {
        assertSorted(new int[]{7, 7, 7}, new int[]{7, 7, 7});
    }

    @Test
    void negativesAndZero() {
        assertSorted(new int[]{-4, -1, 0, 2}, new int[]{0, -4, 2, -1});
    }

    @Test
    void allNegative() {
        assertSorted(new int[]{-9, -5, -2}, new int[]{-2, -9, -5});
    }

    @Test
    void integerLimits() {
        assertSorted(new int[]{Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE},
                new int[]{Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1});
    }

    @Test
    void sortingTwiceKeepsSameResult() {
        int[] numbers = {5, 0, -1, 5, 2};
        InterviewPrep.selectionSort(numbers);
        assertSorted(new int[]{-1, 0, 2, 5, 5}, numbers);
    }
}
