import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterviewPrepCollectEvenNumbersTest {
    private void assertEvens(Integer[] expected, Integer... values) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(values));
        ArrayList<Integer> original = new ArrayList<>(numbers);
        ArrayList<Integer> result = InterviewPrep.collectEvenNumbers(numbers);
        assertEquals(Arrays.asList(expected), result);
        assertEquals(original, numbers, "Input must remain unchanged");
        assertNotSame(numbers, result, "Return a new list");
    }

    @Test
    void exampleList() {
        assertEvens(new Integer[]{2, 4, 2}, 3, 2, 4, 2, 7);
    }

    @Test
    void emptyList() {
        assertEvens(new Integer[]{});
    }

    @Test
    void allOdd() {
        assertEvens(new Integer[]{}, 1, 3, 5);
    }

    @Test
    void allEven() {
        assertEvens(new Integer[]{8, 2, 6}, 8, 2, 6);
    }

    @Test
    void negativeValuesAndZero() {
        assertEvens(new Integer[]{-4, 0, -2}, -4, -3, 0, 5, -2);
    }

    @Test
    void preservesDuplicatesAndOrder() {
        assertEvens(new Integer[]{6, 2, 6, 4}, 6, 1, 2, 6, 3, 4);
    }

    @Test
    void singleEven() {
        assertEvens(new Integer[]{2}, 2);
    }

    @Test
    void singleOdd() {
        assertEvens(new Integer[]{}, -3);
    }

    @Test
    void repeatedZeros() {
        assertEvens(new Integer[]{0, 0, 0}, 0, 0, 0);
    }

    @Test
    void integerLimits() {
        assertEvens(new Integer[]{Integer.MIN_VALUE}, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
}
