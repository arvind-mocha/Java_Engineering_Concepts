import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class InterviewPrepProductExceptSelfTest {
    private void assertProducts(int[] expected, int[] numbers) {
        int[] original = numbers.clone();
        int[] result = InterviewPrep.productExceptSelf(numbers);
        assertArrayEquals(expected, result);
        assertArrayEquals(original, numbers, "Input must remain unchanged");
        assertNotSame(numbers, result, "Return a new array");
    }

    @Test
    void exampleArray() {
        assertProducts(new int[]{24, 12, 8, 6}, new int[]{1, 2, 3, 4});
    }

    @Test
    void emptyArray() {
        assertProducts(new int[0], new int[0]);
    }

    @Test
    void singleElement() {
        assertProducts(new int[]{1}, new int[]{7});
        assertProducts(new int[]{1}, new int[]{0});
    }

    @Test
    void twoElements() {
        assertProducts(new int[]{5, 2}, new int[]{2, 5});
    }

    @Test
    void oneZeroInMiddle() {
        assertProducts(new int[]{0, 8, 0}, new int[]{2, 0, 4});
    }

    @Test
    void zeroAtStart() {
        assertProducts(new int[]{6, 0, 0}, new int[]{0, 2, 3});
    }

    @Test
    void zeroAtEnd() {
        assertProducts(new int[]{0, 0, 6}, new int[]{2, 3, 0});
    }

    @Test
    void twoZeros() {
        assertProducts(new int[]{0, 0, 0}, new int[]{0, 3, 0});
    }

    @Test
    void allZeros() {
        assertProducts(new int[]{0, 0, 0}, new int[]{0, 0, 0});
    }

    @Test
    void mixedSigns() {
        assertProducts(new int[]{-24, 12, -8, 6}, new int[]{-1, 2, -3, 4});
    }

    @Test
    void allNegative() {
        assertProducts(new int[]{-24, -12, -8, -6}, new int[]{-1, -2, -3, -4});
    }

    @Test
    void repeatedValues() {
        assertProducts(new int[]{8, 8, 8, 8}, new int[]{2, 2, 2, 2});
    }
}
