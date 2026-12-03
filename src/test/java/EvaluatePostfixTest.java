import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EvaluatePostfixTest {
    @Test
    void singleNumber() {
        assertEquals(42, StackProblems.evaluatePostfix(new String[]{"42"}));
    }

    @Test
    void singleNegativeNumber() {
        assertEquals(-12, StackProblems.evaluatePostfix(new String[]{"-12"}));
    }

    @Test
    void addition() {
        assertEquals(12, StackProblems.evaluatePostfix(new String[]{"7", "5", "+"}));
    }

    @Test
    void subtractionPreservesOperandOrder() {
        assertEquals(5, StackProblems.evaluatePostfix(new String[]{"8", "3", "-"}));
    }

    @Test
    void multiplicationWithNegativeOperand() {
        assertEquals(-12, StackProblems.evaluatePostfix(new String[]{"-3", "4", "*"}));
    }

    @Test
    void divisionPreservesOperandOrder() {
        assertEquals(4, StackProblems.evaluatePostfix(new String[]{"20", "5", "/"}));
    }

    @Test
    void negativeDivisionTruncatesTowardZero() {
        assertEquals(-3, StackProblems.evaluatePostfix(new String[]{"-7", "2", "/"}));
    }

    @Test
    void zeroResult() {
        assertEquals(0, StackProblems.evaluatePostfix(new String[]{"5", "5", "-"}));
    }

    @Test
    void sampleExpression() {
        assertEquals(9, StackProblems.evaluatePostfix(new String[]{"2", "1", "+", "3", "*"}));
    }

    @Test
    void divisionWithinExpression() {
        assertEquals(6, StackProblems.evaluatePostfix(new String[]{"4", "13", "5", "/", "+"}));
    }

    @Test
    void twoSubexpressionsBeforeOperator() {
        assertEquals(14, StackProblems.evaluatePostfix(new String[]{"5", "1", "2", "+", "4", "*", "+", "3", "-"}));
    }

    @Test
    void inputIsUnchanged() {
        String[] tokens = {"10", "2", "3", "+", "/"};
        String[] original = tokens.clone();
        assertEquals(2, StackProblems.evaluatePostfix(tokens));
        assertArrayEquals(original, tokens);
    }
}
