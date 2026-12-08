import java.awt.event.MouseAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class InterviewPrep {
    // Learning order: two pointers, sliding window, binary search,
    // prefix sums, sorting, and subarrays.
    // Finish the array section with these 2D-array exercises, one at a time:
    // 1. Main diagonal sum.
    // 2. Secondary diagonal sum.
    // 3. Both diagonals sum (count an odd-sized matrix's center only once).
    // 4. Check whether a square matrix is diagonal.
    // 5. Check whether a rectangular matrix is Toeplitz
    //    (each top-left to bottom-right diagonal contains equal values).
    // String learning order: palindrome/two pointers, character frequency,
    // anagrams, substrings/sliding window, and pattern matching.

    public static void invokeProblems() {
        // reverseArrayExample();
        // moveZerosExample();
        // twoSumSortedExample();
        // maxWindowSumExample();
        // binarySearchExample();
        // buildPrefixSumsExample();
        // selectionSortExample();
        // maxSubarraySumExample();
        // mainDiagonalSumExample();
        // secondaryDiagonalSumExample();
        // bothDiagonalsSumExample();
        // isDiagonalMatrixExample();
        // isToeplitzMatrixExample();
        // collectEvenNumbersExample();
        // removeAllOccurrencesExample();
        // productExceptSelfExample();
        // isPalindromeExample();
        // countLettersExample();
        // isAnagramExample();
        // longestUniqueSubstringLengthExample();
        findFirstOccurrenceExample();
    }

    public static void findFirstOccurrenceExample() {
        String text = "sadbutsad";
        String pattern = "sad";
        System.out.println("First occurrence index: " + findFirstOccurrence(text, pattern));
        // Expected output: First occurrence index: 0
        // "sad" occurs at indices 0 and 6; return the first one.
    }

    /**
     * Problem 21 (Strings / pattern matching): Find the first occurrence of pattern.
     * Return the smallest zero-based starting index where the entire pattern
     * appears contiguously in text. Return -1 if it does not appear.
     * Assume both strings are non-null and contain only ASCII characters.
     * Comparison is case-sensitive; spaces and punctuation count literally.
     * An empty pattern returns 0, including when text is empty.
     * A non-empty pattern longer than text returns -1.
     * Use loops and charAt() to compare each possible starting position.
     * Do not use indexOf(), contains(), substring(), regex, streams,
     * collections, or character-array copies.
     * Hint: For a candidate start, compare text[start + j] with pattern[j].
     * A mismatch rejects that candidate; a match requires every character.
     * Do not skip overlapping candidate positions.
     * Aim for O((n - m + 1) * m) worst-case comparisons for 1 <= m <= n,
     * where n is text length and m is pattern length, and O(1) extra space.
     * This exercise uses direct matching; faster algorithms can come later.
     * Examples:
     * "sadbutsad", "sad" -> 0
     * "hello", "ll" -> 2
     * "aaaab", "aaab" -> 1
     * "hello", "world" -> -1
     * "abc", "" -> 0
     */
    public static int findFirstOccurrence(String text, String pattern) {
        if(pattern == "") return 0;
        int left = 0;
        int patternIndex = 0;
        int[] arr = new int[128];

        for(int i=0; i< text.length();i++){
            char currentChar = text.charAt(i);
            arr[text.charAt(i)] += 1;


        }

       return -1;
    }

    public static void longestUniqueSubstringLengthExample() {
        String text = "davdfvags";
        System.out.println("Longest unique substring length: " + longestUniqueSubstringLength(text));
        // Expected output: Longest unique substring length: 3
        // "abc", "bca", and "cab" are valid longest substrings.
    }

    /**
     * Problem 20 (Strings / sliding window): Return the length of the longest
     * substring that contains no repeated characters.
     * A substring is contiguous: you may not skip characters.
     * Return the length, not the substring itself. Empty input returns 0.
     * Assume text is non-null and contains only ASCII characters (codes 0-127).
     * Comparison is case-sensitive; spaces, digits, and punctuation count.
     * Use a sliding window and a fixed-size tracking array of length 128.
     * Do not use streams, collections, sorting, or create substring copies.
     * Hint: Extend the right boundary. When a character repeats inside the
     * window, move the left boundary until the window is valid again.
     * Alternatively, track last-seen positions; the left boundary must never
     * move backward. Track the greatest valid window length seen so far.
     * Aim for O(n) time and O(1) extra space for the fixed ASCII alphabet.
     * Examples:
     * "davdfvgs -> 5
     * "abcabcbb" -> 3
     * "bbbbb" -> 1
     * "pwwkew" -> 3 ("wke", not the non-contiguous "pwke")
     * "abba" -> 2
     * "" -> 0
     */
    public static int longestUniqueSubstringLength(String text) {
        int[] counts = new int[128];
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < text.length(); right++) {
            char current = text.charAt(right);
            counts[current]++;

            while(counts[current] > 1){
                counts[text.charAt(left)] --;
                left ++;
            }

            maxLength = Math.max(maxLength, right-left+1);
        }

        return maxLength;
    }

    public static void isAnagramExample() {
        String first = "listen";
        String second = "silent";
        System.out.println("Are anagrams: " + isAnagram(first, second));
        // Expected output: Are anagrams: true
    }

    /**
     * Problem 19 (Strings / anagrams): Check whether two strings are anagrams.
     * Anagrams contain exactly the same letters with the same occurrence counts,
     * possibly in a different order. Repeated letters must match in count.
     * Identical strings are also anagrams. Two empty strings return true.
     * Assume both inputs are non-null and contain only lowercase English a-z.
     * Use loops and fixed-size frequency arrays; you may reuse countLetters().
     * Do not sort, use streams, maps, or repeatedly search one string for letters.
     * Hint: Different lengths cannot be anagrams. For equal lengths, compare
     * all 26 letter counts, or increment counts for one string and decrement
     * them for the other, then check whether every count is zero.
     * Aim for O(n + m) time and O(1) extra space for input lengths n and m.
     * Examples:
     * "listen", "silent" -> true
     * "aabb", "abab" -> true
     * "aabb", "abbb" -> false
     * "rat", "car" -> false
     * "", "" -> true
     */
    public static boolean isAnagram(String first, String second) {
       if(first.length() != second.length()) return false;

       int[] alpha = new int[26];

       for(int i=0; i<first.length();i++){
            alpha[first.charAt(i) - 'a'] += 1;
       }

       for(int i=0; i<second.length();i++){
           int count = alpha[second.charAt(i) - 'a'] -= 1;
           if (count < 0) return false;
       }

       return true;
    }

    public static void countLettersExample() {
        String text = "banana";
        int[] counts = countLetters(text);
        System.out.println("a: " + counts['a' - 'a']);
        System.out.println("b: " + counts['b' - 'a']);
        System.out.println("n: " + counts['n' - 'a']);
        // Expected output:
        // a: 3
        // b: 1
        // n: 2
        // All other entries must be 0.
    }

    /**
     * Problem 18 (Strings / frequency): Count occurrences of each lowercase letter.
     * Return a new int[26]: index 0 counts 'a', index 1 counts 'b',
     * and so on through index 25 for 'z'. Missing letters have count 0.
     * Assume text is non-null and contains only lowercase English letters a-z.
     * Empty input returns an array of 26 zeros. Compute fresh counts on each call.
     * Use a loop, charAt(index), and an array. Do not use streams,
     * maps, sorting, or repeated searches for each letter.
     * Hint: Subtracting 'a' from a character maps it to an array index:
     * 'a' - 'a' = 0, 'b' - 'a' = 1, 'z' - 'a' = 25.
     * Aim for O(n) time and O(1) space: the 26-element result has fixed size.
     * Examples (only non-zero counts shown; return all 26 entries):
     * "banana" -> a=3, b=1, n=2
     * "aabbc" -> a=2, b=2, c=1
     * "z" -> z=1
     * "" -> all counts 0
     */
    public static int[] countLetters(String text) {
        int[] alpha = new int[26];
        for(int i=0;i<text.length();i++){
            alpha[text.charAt(i) - 'a'] += 1;
        }

        return alpha;
    }

    public static void isPalindromeExample() {
        String text = "racecar";
        System.out.println("Is palindrome: " + isPalindrome(text));
        // Expected output: Is palindrome: true
    }

    /**
     * Problem 17 (Strings / two pointers): Check whether text is a palindrome.
     * A palindrome reads exactly the same forward and backward.
     * Assume text is non-null and contains only ASCII characters.
     * Comparison is case-sensitive. Spaces and punctuation count as characters;
     * do not remove them or change case. Empty and single-character strings
     * return true.
     * Strings are immutable. Use length() and charAt(index) to inspect text.
     * Compare opposite characters with two pointers moving inward.
     * Do not reverse the string, create a char array, use streams, or allocate
     * another string, StringBuilder, or collection.
     * Aim for O(n) time and O(1) extra space.
     * Examples:
     * "racecar" -> true
     * "abba" -> true
     * "abca" -> false
     * "Aa" -> false
     * "" -> true
     */
    public static boolean isPalindrome(String text) {
        int right = text.length()-1;

        for(int i=0 ;i<text.length();i++){
            if(text.charAt(i) != text.charAt(right)) return false;
            right--;
            if(i >= right) break;
        }

        return true;
    }

    public static void productExceptSelfExample() {
        int[] numbers = {1, 2, 3, 4};
        System.out.println("Products except self: " + Arrays.toString(productExceptSelf(numbers)));
        // Expected output: Products except self: [24, 12, 8, 6]
        // At index 1, exclude 2: 1 * 3 * 4 = 12.
    }

    /**
     * Problem 16 (Arrays): Return the product of all other elements at each index.
     * result[i] is the product of every numbers[j] where j != i.
     * Exclude only the current position, not all occurrences of its value.
     * Return a new array of the same length and keep the input unchanged.
     * Assume numbers is non-null and all prefix, suffix, and output products
     * fit in int. Values may be positive, negative, or zero.
     * Empty input returns an empty array. For one element, return [1],
     * because the product of no elements is defined as 1.
     * Do not use division, streams, collections, or nested loops.
     * Hint: The answer at each index is the product to its left multiplied
     * by the product to its right. Store left products in the result during
     * one pass, then incorporate right products during a backward pass.
     * Running products should start at 1, the identity for multiplication.
     * Aim for O(n) time and O(1) extra space apart from the O(n) result array.
     * Examples:
     * [1, 2, 3, 4] -> [24, 12, 8, 6]
     * [2, 0, 4] -> [0, 8, 0]
     * [0, 3, 0] -> [0, 0, 0]
     * [-1, 2, -3, 4] -> [-24, 12, -8, 6]
     * [7] -> [1]
     * [] -> []
     */

    public static int[] productExceptSelf(int[] numbers) {
//        int product = 1;
//        int zeroCounter = 0;
//        for (int number : numbers) {
//            if (number == 0) zeroCounter++;
//            if (number != 0) product *= number;
//            if (zeroCounter > 1) {
//                product = 0;
//                break;
//            }
//        }
//
//        int[] newArr = new int[numbers.length];
//        if (product == 0) return newArr;
//
//        for(int i=0; i<numbers.length;i++){
//            if(zeroCounter == 1){
//                if(numbers[i] == 0) newArr[i] = product;
//            }else {
//                newArr[i] = Math.divideExact(product, numbers[i]);
//            }
//        }
//
//        return newArr;

        int[] newArr = new int[numbers.length];

        int product = 1;

        for(int i=0; i<numbers.length;i++){
            newArr[i] = product;
            product *= numbers[i];
        }

        int rightProduct = 1;
        for(int i=numbers.length-1; i>=0;i--){
            newArr[i] *= rightProduct;
            rightProduct *= numbers[i];
        }

        return newArr;
    }

    public static void removeAllOccurrencesExample() {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(3, 2, 2, 4, 2, 7));
        int target = 2;
        removeAllOccurrences(numbers, target);
        System.out.println("After removal: " + numbers);
        // Expected output: After removal: [3, 4, 7]
    }

    /**
     * Problem 15 (ArrayList): Remove every occurrence of target from the input list.
     * Modify the original list and preserve the relative order of remaining values.
     * Assume numbers is non-null and contains no null elements.
     * Values and target may be any int. An empty list stays empty.
     * If all values match, the list becomes empty. If none match, it stays unchanged.
     * Practice size(), get(index), and remove(index). Use a loop, not removeIf(),
     * removeAll(), streams, or another collection or array.
     * Important: remove(int) removes by index; remove(Object) removes by value.
     * Removing an element shifts all subsequent elements one position left.
     * Hint: Iterate from the last index toward zero so shifting cannot cause
     * you to skip adjacent matches.
     * Repeated indexed removal can take O(n^2) time in the worst case because
     * of shifting. That is acceptable for this exercise; use O(1) extra space.
     * Examples:
     * [3, 2, 2, 4, 2, 7], target 2 -> [3, 4, 7]
     * [2, 2], target 2 -> []
     * [1, 3], target 2 -> [1, 3]
     * [], target 2 -> []
     */
    public static void removeAllOccurrences(ArrayList<Integer> numbers, int target) {
        numbers.removeIf(number -> number == target);
    }

    public static void collectEvenNumbersExample() {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(3, 2, 4, 2, 7));
        System.out.println("Even numbers: " + collectEvenNumbers(numbers));
        // Expected output: Even numbers: [2, 4, 2]
        // The original list must remain [3, 2, 4, 2, 7].
    }

    /**
     * Problem 14 (ArrayList): Return a new ArrayList containing only even numbers.
     * Preserve their original order and keep duplicates.
     * ArrayList grows as values are added. Use Integer, not int, as its type
     * parameter; Java handles boxing and unboxing between Integer and int.
     * Useful methods: size(), get(index), and add(value).
     * Assume numbers is non-null and contains no null elements.
     * Include zero and negative even numbers. Return an empty list if the
     * input is empty or contains no even values. Always return a new list.
     * Do not modify the input, use streams, or use removeIf().
     * Use a loop and a new ArrayList<Integer> to collect the result.
     * Aim for O(n) time and O(k) result space for k matching elements
     * (O(1) additional variables apart from that list).
     * Examples:
     * [3, 2, 4, 2, 7] -> [2, 4, 2]
     * [-4, -3, 0, 5] -> [-4, 0]
     * [1, 3] -> []
     * [] -> []
     */
    public static ArrayList<Integer> collectEvenNumbers(ArrayList<Integer> numbers) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int number : numbers){
            if(number % 2 == 0) arr.add(number);
        }
        return arr;
    }

    public static void isToeplitzMatrixExample() {
        int[][] matrix = {
                {1, 2, 3, 4},
                {5, 1, 2, 3},
                {9, 5, 1, 2}
        };
        System.out.println("Is Toeplitz matrix: " + isToeplitzMatrix(matrix));
        // Expected output: Is Toeplitz matrix: true
    }

    /**
     * Problem 13 (2D arrays): Return true if the matrix is Toeplitz.
     * Every top-left to bottom-right diagonal must contain equal values.
     * Different diagonals may contain different values; check all diagonals,
     * not only the main diagonal. Values outside the main diagonal need not be zero.
     * Assume matrix and its rows are non-null and all rows have equal length.
     * The matrix may be rectangular, and values may be any int.
     * Empty, zero-column, single-row, and single-column matrices return true.
     * Do not modify the matrix, use streams, or use collections.
     * Hint: A cell with a top-left neighbor must equal that neighbor.
     * Use nested loops and return false as soon as you find a mismatch.
     * Aim for O(rows * columns) worst-case time and O(1) extra space.
     * Examples:
     * [[1, 2, 3], [4, 1, 2]] -> true
     * [[1, 2, 3], [4, 1, 9]] -> false
     * [[1, 2, 3]] -> true
     * [] -> true
     */
    public static boolean isToeplitzMatrix(int[][] matrix) {
        for(int i=0; i<matrix.length-1;i++){
            for(int j=0; j<matrix[i].length-1;j++){
                if(matrix[i][j] != matrix[i+1][j+1]) return false;
            }
        }
        return true;
    }

    public static void isDiagonalMatrixExample() {
        int[][] matrix = {
                {4, 0, 0},
                {0, 7, 0},
                {0, 0, 2}
        };
        System.out.println("Is diagonal matrix: " + isDiagonalMatrix(matrix));
        // Expected output: Is diagonal matrix: true
    }

    /**
     * Problem 12 (2D arrays): Return true if the matrix is diagonal.
     * Every cell outside the main diagonal must be zero.
     * Main-diagonal values may be positive, negative, or zero; they need
     * not be equal. The secondary diagonal has no special exemption.
     * Assume matrix and its rows are non-null and the matrix is square.
     * Empty, 1x1, and all-zero matrices return true.
     * Do not modify the matrix, use streams, or use collections.
     * Use nested loops to inspect the cells. Return false as soon as
     * you find a non-zero value outside the main diagonal.
     * Hint: Main-diagonal cells have equal row and column indices.
     * Aim for O(n^2) worst-case time and O(1) extra space,
     * where n is the side length.
     * Examples:
     * [[4, 0], [0, 7]] -> true
     * [[0, 0], [0, -7]] -> true
     * [[4, 3], [0, 7]] -> false
     * [] -> true
     */
    public static boolean isDiagonalMatrix(int[][] matrix) {
        for(int i=0 ;i<matrix.length;i++){
            for(int j=0;j<matrix.length;j++){
                if(i==j)continue;

                if(matrix[i][j] != 0) return false;
            }
        }

        return true;
    }

    public static void bothDiagonalsSumExample() {
        int[][] matrix = {
                {1, 2, 8},
                {4, 5, 6},
                {3, 7, 9}
        };
        System.out.println("Both diagonals sum: " + bothDiagonalsSum(matrix));
        // Expected output: Both diagonals sum: 26
        // Main: 1 + 5 + 9. Secondary: 8 + 5 + 3.
        // The center 5 belongs to both diagonals but must count only once.
    }

    /**
     * Problem 11 (2D arrays): Return the sum of both diagonals of a square matrix.
     * Include every position on the main or secondary diagonal exactly once.
     * Equal values at different positions must still count separately.
     * Odd-sized matrices have one shared center; even-sized matrices do not.
     * Assume matrix and its rows are non-null and the matrix is square.
     * Values may be negative. Assume all intermediate and final sums fit in int.
     * An empty matrix returns 0. A 1x1 matrix returns its only value once.
     * Do not modify the matrix, use streams, or use collections.
     * Use one loop over the rows and visit only diagonal positions.
     * Hint: Compare the two diagonal column indices in each row to
     * decide whether they refer to the same cell.
     * Aim for O(n) time and O(1) extra space, where n is the side length.
     * Examples:
     * [[1, 2, 8], [4, 5, 6], [3, 7, 9]] -> 26
     * [[1, 2], [3, 4]] -> 10
     * [[7]] -> 7
     * [] -> 0
     */
    public static int bothDiagonalsSum(int[][] matrix) {
        int sum = 0;
        int left = 0;
        int right = matrix.length-1;
        for(int i=0 ;i<matrix.length;i++){
            if(left == right) sum += matrix[i][left];
            else sum += matrix[i][left] + matrix[i][right];
            left ++;
            right --;
        }

        return sum;
    }

    public static void secondaryDiagonalSumExample() {
        int[][] matrix = {
                {1, 2, 8},
                {4, 5, 6},
                {3, 7, 9}
        };
        System.out.println("Secondary diagonal sum: " + secondaryDiagonalSum(matrix));
        // Expected output: Secondary diagonal sum: 16
        // The secondary diagonal contains 8, 5, and 3.
    }

    /**
     * Problem 10 (2D arrays): Return the sum of the secondary diagonal.
     * This diagonal runs from top-right to bottom-left.
     * As the row index increases, the column index decreases.
     * Hint: For a square matrix of side length n, the row and column
     * indices on this diagonal add up to n - 1.
     * Assume matrix and its rows are non-null and the matrix is square.
     * Values may be negative. Assume the diagonal sum fits in int.
     * An empty matrix returns 0. A 1x1 matrix returns its only value.
     * Do not modify the matrix, use streams, or use collections.
     * Use one loop that visits only the diagonal, not every cell.
     * Aim for O(n) time and O(1) extra space, where n is the side length.
     * Examples:
     * [[1, 2, 8], [4, 5, 6], [3, 7, 9]] -> 16
     * [[1, 7], [3, 4]] -> 10
     * [[-7]] -> -7
     * [] -> 0
     */
    public static int secondaryDiagonalSum(int[][] matrix) {
        int sum = 0;
        int counter = 0;
        for(int i=matrix.length-1; i>=0; i--){
            sum += matrix[counter][i];
            counter ++;
        }
        return sum;
    }

    public static void mainDiagonalSumExample() {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println("Main diagonal sum: " + mainDiagonalSum(matrix));
        // Expected output: Main diagonal sum: 15
        // The main diagonal contains 1, 5, and 9.
    }

    /**
     * Problem 9 (2D arrays): Return the sum of the main diagonal.
     * The main diagonal runs from top-left to bottom-right.
     * Access a cell with matrix[row][column]; main-diagonal cells have
     * equal row and column indices.
     * Assume matrix and its rows are non-null and the matrix is square:
     * an n-row matrix has n columns in every row.
     * Values may be negative. Assume the diagonal sum fits in int.
     * An empty matrix returns 0. A 1x1 matrix returns its only value.
     * Do not modify the matrix, use streams, or use collections.
     * Use one loop that visits only the diagonal, not every cell.
     * Aim for O(n) time and O(1) extra space, where n is the side length.
     * Examples:
     * [[1, 2, 3], [4, 5, 6], [7, 8, 9]] -> 15
     * [[1, 2], [3, 4]] -> 5
     * [[-7]] -> -7
     * [] -> 0
     */
    public static int mainDiagonalSum(int[][] matrix) {
        int sum = 0;
        for(int i=0; i<matrix.length;i++){
            sum += matrix[i][i];
        }

        return sum;
    }

    public static void maxSubarraySumExample() {
        int[] numbers = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Maximum subarray sum: " + maxSubarraySum(numbers));
        // Expected output: Maximum subarray sum: 6
        // The consecutive elements [4, -1, 2, 1] sum to 6.
    }

    /**
     * Problem 8 (Subarrays): Return the largest sum of a non-empty subarray.
     * A subarray contains consecutive elements in their original order.
     * Its length can be anything from 1 to numbers.length; there is no fixed k.
     * Return the sum, not the elements or indices.
     * Assume numbers is non-null, non-empty, and every contiguous sum fits in int.
     * Values may be negative. You must select at least one element, so an
     * all-negative input returns its largest element, not 0.
     * Do not modify or sort the input, use collections or streams,
     * or enumerate all subarrays using nested loops.
     * Hint (Kadane's algorithm): At each element, decide whether to extend
     * the previous subarray or start a new one at the current element.
     * Track the best sum ending here separately from the best sum overall.
     * Aim for O(n) time and O(1) extra space.
     * Examples:
     * [-2, 1, -3, 4, -1, 2, 1, -5, 4] -> 6
     * [-4, -2, -7, -1] -> -1
     * [2, 3, 1] -> 6
     * [5] -> 5
     */
    public static int maxSubarraySum(int[] numbers) {
       int sum = numbers[0];
       int maxSum = numbers[0];

       for(int i=1; i<numbers.length;i++){
           sum = Math.max(numbers[i], numbers[i] + sum);
           maxSum = Math.max(maxSum, sum);
       }

       return maxSum;
    }

    public static void selectionSortExample() {
        int[] numbers = {4, 2, 5, 1, 3};
        selectionSort(numbers);
        System.out.println("Sorted array: " + Arrays.toString(numbers));
        // Expected output: Sorted array: [1, 2, 3, 4, 5]
    }

    /**
     * Problem 7 (Sorting): Sort an array in ascending order using selection sort.
     * Modify the original array; preserve every value and its occurrence count.
     * On each pass, find the index of the smallest value in the unsorted
     * section, then swap it with the first element of that section.
     * After each pass, the sorted section on the left grows by one element.
     * Assume numbers is non-null. Values may be any int, including duplicates.
     * Empty and single-element arrays stay unchanged.
     * Use loops and a temporary variable for swapping. Do not allocate
     * another array, use collections or streams, or call a sorting library.
     * This exercise intentionally uses O(n^2) time and O(1) extra space.
     * Selection sort is useful for learning sorting mechanics; it is
     * generally inefficient for large arrays.
     * Examples:
     * [4, 2, 5, 1, 3] -> [1, 2, 3, 4, 5]
     * [3, 1, 3, 2] -> [1, 2, 3, 3]
     * [0, -4, 2, -1] -> [-4, -1, 0, 2]
     * [] -> []
     */
    public static void selectionSort(int[] numbers) {
       for(int i=0; i<numbers.length-1;i++){
           int smallestIndex = i;
           for(int j=i+1; j<numbers.length;j++){
               if(numbers[j] < numbers[smallestIndex]) {
                   smallestIndex = j;
               }
           }
           if(i != smallestIndex){
                int temp = numbers[i];
                numbers[i] = numbers[smallestIndex];
                numbers[smallestIndex] = temp;
           }
       }
    }

    public static void buildPrefixSumsExample() {
        int[] numbers = {2, 4, 1, 5};
        int[] prefix = buildPrefixSums(numbers);
        System.out.println("Prefix sums: " + Arrays.toString(prefix));
        // Expected output: Prefix sums: [0, 2, 6, 7, 12]
        // Sum from index 1 through 3 = prefix[4] - prefix[1] = 10.
    }

    /**
     * Problem 6 (Prefix sums): Build a cumulative-sum array.
     * Return a new int[] of length numbers.length + 1.
     * prefix[0] must be 0. For each i, prefix[i + 1] is the sum
     * of numbers[0] through numbers[i], inclusive.
     * This allows an inclusive range sum [left, right] to be calculated
     * later as prefix[right + 1] - prefix[left], without another loop.
     * Assume numbers is non-null and every contiguous sum fits in int.
     * Values may be negative. An empty input returns [0].
     * Do not modify the input, use streams, or use collections.
     * Build the result with a single loop; do not recalculate each sum.
     * Aim for O(n) time and O(n) space for the returned array,
     * with O(1) extra space apart from that result.
     * Examples:
     * [2, 4, 1, 5] -> [0, 2, 6, 7, 12]
     * [3, -2, 4] -> [0, 3, 1, 5]
     * [7] -> [0, 7]
     * [] -> [0]
     */
    public static int[] buildPrefixSums(int[] numbers) {
        int[] newArr = new int[numbers.length+1];
        newArr[0] = 0;
        if(numbers.length == 0) return newArr;
        for(int i=0 ;i<numbers.length;i++){
            newArr[i+1] = newArr[i] + numbers[i];
        }
        return newArr;
    }

    public static void binarySearchExample() {
        int[] numbers = {2, 5, 8, 12, 16, 23, 38};
        int target = 16;
        System.out.println("Target index: " + binarySearch(numbers, target));
        // Expected output: Target index: 4
    }

    /**
     * Problem 5 (Binary search): Find a target in a sorted array.
     * Return its zero-based index, or -1 if it is absent.
     * Assume numbers is non-null and sorted in non-decreasing order.
     * If the target appears more than once, return any matching index.
     * An empty array returns -1. Values may be any int.
     * Do not modify the input or use Arrays.binarySearch(), streams,
     * collections, or recursion. Use an iterative binary search.
     * Track the inclusive search range using left and right indices.
     * Hint: Compare the middle value with target and discard the half
     * that cannot contain it. Exclude the checked middle index when updating.
     * Calculate the middle index as left + (right - left) / 2.
     * Aim for O(log n) time and O(1) extra space.
     * Examples:
     * [2, 5, 8, 12, 16, 23, 38], target 16 -> 4
     * [2, 5, 8], target 6 -> -1
     * [3, 3, 3], target 3 -> any of 0, 1, 2
     * [], target 5 -> -1
     */
    public static int binarySearch(int[] numbers, int target) {
        int mid = Math.floorDiv(numbers.length, 2);

        if(numbers.length == 0){
            return -1;
        }
        
        if(target == numbers[mid]) return mid;
        else if (target < numbers[mid]) {
            for(int i=0 ; i<mid;i++){
                if(target== numbers[i]) return i;
            }
        }else {
            for(int i=mid+1; i<numbers.length;i++){
                if(target== numbers[i]) return i;
            }
        }

        return -1;
    }

    public static void maxWindowSumExample() {
        int[] numbers = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println("Maximum window sum: " + maxWindowSum(numbers, k));
        // Expected output: Maximum window sum: 9
        // The consecutive elements [5, 1, 3] have the largest sum.
    }

    /**
     * Problem 4 (Sliding window): Return the largest sum of exactly k
     * consecutive elements. A window is a contiguous section of the array;
     * you cannot skip elements or use fewer than k elements.
     * Values may be negative, and the array is not necessarily sorted.
     * Assume numbers is non-null, 1 <= k <= numbers.length, and all
     * window sums fit in int. Empty arrays and invalid k are outside the contract.
     * Do not modify the input, sort it, use streams, or use collections.
     * Use a fixed-size sliding window, not a nested loop for every window.
     * Hint: When shifting right by one position, subtract the element
     * leaving the window and add the element entering it.
     * Aim for O(n) time and O(1) extra space.
     * Examples:
     * [2, 1, 5, 1, 3, 2], k=3 -> 9
     * [-4, -2, -7, -1], k=2 -> -6
     * [4, 2, 7], k=1 -> 7
     * [4, 2, 7], k=3 -> 13
     */
    public static int maxWindowSum(int[] numbers, int k) {
        int sum = 0;

        for(int i=0; i<k; i++){
            sum += numbers[i];
        }

        int maxSum = sum;

        for(int i=k; i<numbers.length;i++){
            sum -= numbers[i-k];
            sum += numbers[i];
            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }

    public static void twoSumSortedExample() {
        int[] numbers = {2, 7, 11, 15};
        int target = 9;
        System.out.println("Pair indices: " + Arrays.toString(twoSumSorted(numbers, target)));
        // Expected output: Pair indices: [0, 1]
    }

    /**
     * Problem 3 (Two pointers): Find two values whose sum equals target.
     * The input is sorted in non-decreasing order; duplicates are allowed.
     * Return their zero-based indices as {left, right}, with left < right.
     * Return any valid pair if several exist, or new int[0] if none exist.
     * You must use two distinct positions, even when their values are equal.
     * Do not modify the input, use collections, or use nested loops.
     * Assume numbers is non-null and values and target are between
     * -1_000_000 and 1_000_000, so int arithmetic is sufficient.
     * Use pointers starting at opposite ends. Think about how sorted order
     * tells you which pointer to move when the sum is too small or too large.
     * Aim for O(n) time and O(1) extra space, apart from the returned array.
     * Examples:
     * [2, 7, 11, 15], target 9 -> [0, 1]
     * [1, 2, 4, 6, 10], target 8 -> [1, 3]
     * [3, 3], target 6 -> [0, 1]
     * [1, 2, 3], target 7 -> []
     * [], target 0 -> []
     */
    public static int[] twoSumSorted(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length-1;

        while (left < right){
            int req = numbers[left] + numbers[right];

            if(req == target){
                return new int[]{left,right};
            }else if(req > target){
                right --;
            }else {
                left ++;
            }
        }

        return new int[]{};
    }

    public static void moveZerosExample() {
        int[] numbers = {0, 1, 0, 3, 12};
        moveZeros(numbers);
        System.out.println("After moving zeros: " + Arrays.toString(numbers));
        // Expected output: After moving zeros: [1, 3, 12, 0, 0]
    }

    /**
     * Problem 2 (Two pointers): Move all zeros to the end of the array.
     * Preserve the relative order of non-zero elements.
     * Modify the original array; do not create another array or use collections.
     * Assume numbers is non-null. Empty and single-element arrays stay unchanged.
     * Hint: Use one index to scan and another to track where the next
     * non-zero value belongs. Both indices move from left to right.
     * Aim for O(n) time and O(1) extra space.
     * Examples:
     * [0, 1, 0, 3, 12] -> [1, 3, 12, 0, 0]
     * [4, 0, -2, 0, 4] -> [4, -2, 4, 0, 0]
     * [0, 0] -> [0, 0]
     * [1, 2] -> [1, 2]
     * [] -> []
     */
    public static void moveZeros(int[] numbers) {
        int zeroPos = -1;

        for(int i=0; i< numbers.length;i++){
            if(numbers[i] == 0){
                if(zeroPos == -1) zeroPos = i;
            }else if(zeroPos != -1){
                numbers[zeroPos] = numbers[i];
                numbers[i] = 0;
                zeroPos += 1;
            }
        }
    }

    public static void reverseArrayExample() {
        int[] numbers = {4, 8, 2, 7, 9};
        reverseArray(numbers);
        System.out.println("Reversed array: " + Arrays.toString(numbers));
        // Expected output: Reversed array: [9, 7, 2, 8, 4]
    }

    /**
     * Problem 1 (Two pointers): Reverse an array in place.
     * Modify the original array; do not create another array or use collections.
     * Use two indices, starting at opposite ends and moving toward each other.
     * Assume numbers is non-null. Empty and single-element arrays stay unchanged.
     * Aim for O(n) time and O(1) extra space.
     * Examples:
     * [4, 8, 2, 7, 9] -> [9, 7, 2, 8, 4]
     * [1, 2, 3, 4] -> [4, 3, 2, 1]
     * [5] -> [5]
     * [] -> []
     */
    public static void reverseArray(int[] numbers) {
        int left = 0;
        int right = numbers.length-1;

        while (left < right){
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;
            right --; left ++;
        }
    }

    public int[] twoSUm(int[] nums, int target){
        HashMap<Integer, Integer> seen = new HashMap<>();
        for(int i=0; i<nums.length;i++){
            int complimnet = target-nums[i];
            if(seen.containsKey(complimnet)){
                return new int[]{seen.get(complimnet), i};
            }

            seen.put(nums[i], i);
        }

        return new int[]{};
    }
}
