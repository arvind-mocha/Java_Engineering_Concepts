import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RemoveAdjacentDuplicatesTest {
    @Test
    void emptyString() {
        assertEquals("", StackProblems.removeAdjacentDuplicates(""));
    }

    @Test
    void singleCharacter() {
        assertEquals("a", StackProblems.removeAdjacentDuplicates("a"));
    }

    @Test
    void noAdjacentPairsPreservesOrder() {
        assertEquals("abc", StackProblems.removeAdjacentDuplicates("abc"));
    }

    @Test
    void onePairInMiddle() {
        assertEquals("ac", StackProblems.removeAdjacentDuplicates("abbc"));
    }

    @Test
    void removalCreatesAnotherPair() {
        assertEquals("", StackProblems.removeAdjacentDuplicates("abba"));
    }

    @Test
    void sampleInput() {
        assertEquals("ca", StackProblems.removeAdjacentDuplicates("abbaca"));
    }

    @Test
    void multipleCascadingRemovals() {
        assertEquals("ay", StackProblems.removeAdjacentDuplicates("azxxzy"));
    }

    @Test
    void evenLengthRun() {
        assertEquals("", StackProblems.removeAdjacentDuplicates("aaaa"));
    }

    @Test
    void oddLengthRun() {
        assertEquals("a", StackProblems.removeAdjacentDuplicates("aaaaa"));
    }

    @Test
    void multipleSeparatePairs() {
        assertEquals("", StackProblems.removeAdjacentDuplicates("aabbcc"));
    }

    @Test
    void nonAdjacentDuplicatesRemain() {
        assertEquals("abca", StackProblems.removeAdjacentDuplicates("abca"));
    }

    @Test
    void pairsAtBothEnds() {
        assertEquals("bc", StackProblems.removeAdjacentDuplicates("aabcdd"));
    }
}
