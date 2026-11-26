import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IsToeplitzMatrixTest {
    @Test
    void wideRectangle() {
        assertTrue(ProblemSolving.isToeplitzMatrix(new int[][]{
                {1, 2, 3, 4}, {5, 1, 2, 3}, {9, 5, 1, 2}
        }));
    }

    @Test
    void tallRectangle() {
        assertTrue(ProblemSolving.isToeplitzMatrix(new int[][]{
                {1, 2, 3}, {4, 1, 2}, {5, 4, 1}, {6, 5, 4}
        }));
    }

    @Test
    void mismatchOnMainDiagonal() {
        assertFalse(ProblemSolving.isToeplitzMatrix(new int[][]{{1, 2}, {3, 9}}));
    }

    @Test
    void matchingMainDiagonalIsNotEnough() {
        assertFalse(ProblemSolving.isToeplitzMatrix(new int[][]{
                {1, 2, 3}, {4, 1, 9}
        }));
    }

    @Test
    void emptyMatrix() {
        assertTrue(ProblemSolving.isToeplitzMatrix(new int[][]{}));
    }

    @Test
    void noColumns() {
        assertTrue(ProblemSolving.isToeplitzMatrix(new int[][]{{}, {}}));
    }

    @Test
    void singleElement() {
        assertTrue(ProblemSolving.isToeplitzMatrix(new int[][]{{7}}));
    }

    @Test
    void singleRow() {
        assertTrue(ProblemSolving.isToeplitzMatrix(new int[][]{{1, 2, 3, 4}}));
    }

    @Test
    void singleColumn() {
        assertTrue(ProblemSolving.isToeplitzMatrix(new int[][]{{1}, {2}, {3}}));
    }

    @Test
    void negativesAndZero() {
        assertTrue(ProblemSolving.isToeplitzMatrix(new int[][]{
                {0, -1, 2}, {-3, 0, -1}
        }));
    }

    @Test
    void mismatchInLastRow() {
        assertFalse(ProblemSolving.isToeplitzMatrix(new int[][]{
                {1, 2, 3}, {4, 1, 2}, {5, 4, 9}
        }));
    }

    @Test
    void doesNotModifyMatrix() {
        int[][] matrix = {{1, 2, 3}, {4, 1, 2}};
        assertTrue(ProblemSolving.isToeplitzMatrix(matrix));
        assertArrayEquals(new int[]{1, 2, 3}, matrix[0]);
        assertArrayEquals(new int[]{4, 1, 2}, matrix[1]);
    }
}
