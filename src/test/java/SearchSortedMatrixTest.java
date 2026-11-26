import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SearchSortedMatrixTest {
    @Test
    void findsInteriorTarget() {
        assertTrue(ProblemSolving.searchSortedMatrix(new int[][]{
                {1, 4, 7, 11}, {2, 5, 8, 12}, {3, 6, 9, 16}
        }, 8));
    }

    @Test
    void missingTargetWithinRange() {
        assertFalse(ProblemSolving.searchSortedMatrix(new int[][]{
                {1, 4, 7, 11}, {2, 5, 8, 12}, {3, 6, 9, 16}
        }, 10));
    }

    @Test
    void emptyMatrix() {
        assertFalse(ProblemSolving.searchSortedMatrix(new int[][]{}, 5));
    }

    @Test
    void noColumns() {
        assertFalse(ProblemSolving.searchSortedMatrix(new int[][]{{}, {}}, 5));
    }

    @Test
    void singleElement() {
        assertTrue(ProblemSolving.searchSortedMatrix(new int[][]{{7}}, 7));
        assertFalse(ProblemSolving.searchSortedMatrix(new int[][]{{7}}, 8));
    }

    @Test
    void singleRow() {
        assertTrue(ProblemSolving.searchSortedMatrix(new int[][]{{1, 3, 5, 7}}, 5));
        assertFalse(ProblemSolving.searchSortedMatrix(new int[][]{{1, 3, 5, 7}}, 4));
    }

    @Test
    void singleColumn() {
        assertTrue(ProblemSolving.searchSortedMatrix(new int[][]{{1}, {3}, {5}}, 3));
        assertFalse(ProblemSolving.searchSortedMatrix(new int[][]{{1}, {3}, {5}}, 4));
    }

    @Test
    void cornerTargetsAndOutOfRange() {
        int[][] matrix = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};
        assertTrue(ProblemSolving.searchSortedMatrix(matrix, 1));
        assertTrue(ProblemSolving.searchSortedMatrix(matrix, 7));
        assertTrue(ProblemSolving.searchSortedMatrix(matrix, 3));
        assertTrue(ProblemSolving.searchSortedMatrix(matrix, 9));
        assertFalse(ProblemSolving.searchSortedMatrix(matrix, 0));
        assertFalse(ProblemSolving.searchSortedMatrix(matrix, 10));
    }

    @Test
    void duplicateValues() {
        int[][] matrix = {{1, 2, 2}, {2, 2, 3}};
        assertTrue(ProblemSolving.searchSortedMatrix(matrix, 2));
        assertFalse(ProblemSolving.searchSortedMatrix(matrix, 4));
    }

    @Test
    void negativesAndZero() {
        int[][] matrix = {{-9, -3, 0}, {-5, -1, 2}};
        assertTrue(ProblemSolving.searchSortedMatrix(matrix, -5));
        assertTrue(ProblemSolving.searchSortedMatrix(matrix, 0));
        assertFalse(ProblemSolving.searchSortedMatrix(matrix, -2));
    }

    @Test
    void tallRectangle() {
        assertTrue(ProblemSolving.searchSortedMatrix(new int[][]{
                {1, 10}, {2, 11}, {3, 12}, {4, 13}
        }, 4));
    }

    @Test
    void doesNotModifyMatrix() {
        int[][] matrix = {{1, 4, 7}, {2, 5, 8}};
        assertTrue(ProblemSolving.searchSortedMatrix(matrix, 5));
        assertFalse(ProblemSolving.searchSortedMatrix(matrix, 6));
        assertArrayEquals(new int[]{1, 4, 7}, matrix[0]);
        assertArrayEquals(new int[]{2, 5, 8}, matrix[1]);
    }
}
