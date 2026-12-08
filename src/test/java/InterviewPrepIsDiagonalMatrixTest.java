import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InterviewPrepIsDiagonalMatrixTest {
    @Test
    void validDiagonalMatrix() {
        assertTrue(InterviewPrep.isDiagonalMatrix(new int[][]{
                {4, 0, 0}, {0, 7, 0}, {0, 0, 2}
        }));
    }

    @Test
    void emptyMatrix() {
        assertTrue(InterviewPrep.isDiagonalMatrix(new int[][]{}));
    }

    @Test
    void singleElement() {
        assertTrue(InterviewPrep.isDiagonalMatrix(new int[][]{{-7}}));
    }

    @Test
    void allZeros() {
        assertTrue(InterviewPrep.isDiagonalMatrix(new int[][]{
                {0, 0}, {0, 0}
        }));
    }

    @Test
    void zeroAllowedOnMainDiagonal() {
        assertTrue(InterviewPrep.isDiagonalMatrix(new int[][]{
                {4, 0, 0}, {0, 0, 0}, {0, 0, 2}
        }));
    }

    @Test
    void negativeDiagonalValues() {
        assertTrue(InterviewPrep.isDiagonalMatrix(new int[][]{
                {-4, 0}, {0, -7}
        }));
    }

    @Test
    void nonZeroAboveMainDiagonal() {
        assertFalse(InterviewPrep.isDiagonalMatrix(new int[][]{
                {4, 3, 0}, {0, 7, 0}, {0, 0, 2}
        }));
    }

    @Test
    void nonZeroBelowMainDiagonal() {
        assertFalse(InterviewPrep.isDiagonalMatrix(new int[][]{
                {4, 0, 0}, {3, 7, 0}, {0, 0, 2}
        }));
    }

    @Test
    void secondaryDiagonalIsNotMainDiagonal() {
        assertFalse(InterviewPrep.isDiagonalMatrix(new int[][]{
                {0, 0, 4}, {0, 7, 0}, {2, 0, 0}
        }));
    }

    @Test
    void negativeOutsideMainDiagonal() {
        assertFalse(InterviewPrep.isDiagonalMatrix(new int[][]{
                {4, 0}, {-1, 7}
        }));
    }

    @Test
    void checksLastRowAndColumn() {
        assertFalse(InterviewPrep.isDiagonalMatrix(new int[][]{
                {4, 0, 0}, {0, 7, 0}, {0, 9, 2}
        }));
        assertFalse(InterviewPrep.isDiagonalMatrix(new int[][]{
                {4, 0, 0}, {0, 7, 9}, {0, 0, 2}
        }));
    }

    @Test
    void doesNotModifyMatrix() {
        int[][] matrix = {{4, 3}, {0, 7}};
        assertFalse(InterviewPrep.isDiagonalMatrix(matrix));
        assertArrayEquals(new int[]{4, 3}, matrix[0]);
        assertArrayEquals(new int[]{0, 7}, matrix[1]);
    }
}
