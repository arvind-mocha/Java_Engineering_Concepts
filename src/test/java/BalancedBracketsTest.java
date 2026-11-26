import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BalancedBracketsTest {
    @Test
    void emptyString() {
        assertTrue(StackProblems.isBalancedBrackets(""));
    }

    @Test
    void singlePair() {
        assertTrue(StackProblems.isBalancedBrackets("()"));
        assertTrue(StackProblems.isBalancedBrackets("[]"));
        assertTrue(StackProblems.isBalancedBrackets("{}"));
    }

    @Test
    void separatePairs() {
        assertTrue(StackProblems.isBalancedBrackets("()[]{}"));
    }

    @Test
    void nestedMixedTypes() {
        assertTrue(StackProblems.isBalancedBrackets("{[()]}"));
    }

    @Test
    void nestedAndSeparateGroups() {
        assertTrue(StackProblems.isBalancedBrackets("{([])()}[{}]"));
    }

    @Test
    void crossedPairsAreInvalid() {
        assertFalse(StackProblems.isBalancedBrackets("([)]"));
    }

    @Test
    void mismatchedTypes() {
        assertFalse(StackProblems.isBalancedBrackets("(]"));
    }

    @Test
    void closingBeforeOpening() {
        assertFalse(StackProblems.isBalancedBrackets(")("));
    }

    @Test
    void unclosedOpeningBrackets() {
        assertFalse(StackProblems.isBalancedBrackets("(()"));
    }

    @Test
    void extraClosingBracket() {
        assertFalse(StackProblems.isBalancedBrackets("())"));
    }

    @Test
    void singleOpeningBracket() {
        assertFalse(StackProblems.isBalancedBrackets("("));
    }

    @Test
    void singleClosingBracket() {
        assertFalse(StackProblems.isBalancedBrackets("]"));
    }
}
