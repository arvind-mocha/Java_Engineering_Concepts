import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Stack;

public class StackProblems {
    public static void invokeProblems() {
        // balancedBracketsExample();
        // removeAdjacentDuplicatesExample();
//        evaluatePostfixExample();
    }

    public static void evaluatePostfixExample() {
        String[] tokens = {"2", "1", "+", "3", "*"};
        System.out.println("Postfix result: " + evaluatePostfix(tokens));
        // Equivalent to (2 + 1) * 3
        // Expected output: Postfix result: 9
    }

    /**
     * Problem 24: Evaluate an expression written in postfix notation.
     * In postfix notation, each operator comes after its two operands.
     * Each token is either an integer (possibly negative) or +, -, *, /.
     * Return the final integer result.
     * Division uses Java integer division, which truncates toward zero.
     * Operand order matters: "8", "3", "-" means 8 - 3.
     * Assume tokens is non-null, non-empty, and forms a valid expression.
     * All values and intermediate results fit in int; no divisor is zero.
     * Do not modify tokens.
     * Use java.util.ArrayDeque<Integer> as a stack and a loop.
     * You may use Integer.parseInt() to convert a number token.
     * Aim for O(n) time in the number of tokens and O(n) extra space.
     * Do not use streams or an expression-evaluation library.
     * Examples:
     * ["2", "1", "+", "3", "*"] -> 9
     * ["4", "13", "5", "/", "+"] -> 6
     * ["8", "3", "-"] -> 5
     * ["-7", "2", "/"] -> -3
     * ["42"] -> 42
     */
    public static int evaluatePostfix(String[] tokens) {
        // TODO: Implement your solution.
        throw new UnsupportedOperationException("Implement evaluatePostfix");
    }

    public static void removeAdjacentDuplicatesExample() {
        String text = "abbaca";
        System.out.println("After removing pairs: " + removeAdjacentDuplicates(text));
        // "abbaca" -> "aaca" -> "ca"
        // Expected output: After removing pairs: ca
    }

    /**
     * Problem 23: Repeatedly remove adjacent pairs of equal characters.
     * Each removal deletes exactly two characters. Newly adjacent characters
     * may form another pair, so continue until no adjacent equal pair remains.
     * Return the remaining characters in their original relative order.
     * Assume text is non-null and contains only lowercase English letters.
     * An empty string returns an empty string.
     * Use a stack backed by java.util.ArrayDeque<Character> and loops.
     * You may use a StringBuilder to construct the result.
     * Aim for O(n) time and O(n) extra space. Do not use streams or regex.
     * Examples:
     * "abbaca" -> "ca"
     * "abba" -> ""
     * "aaa" -> "a" (remove pairs, not entire groups)
     * "abca" -> "abca" (equal letters must be adjacent)
     */
    public static String removeAdjacentDuplicates(String text) {
        ArrayDeque<Character> stack = new ArrayDeque<>();

        for(int i=0; i<text.length();i++){
            Character currentChar = text.charAt(i);
            if(stack.isEmpty() || stack.peek() != currentChar){
                stack.push(currentChar);
            }else {
                stack.pop();
            }
        }

        StringBuilder sb = new StringBuilder();

        Iterator<Character> iterator = stack.descendingIterator();

        while (iterator.hasNext()) {
            sb.append(iterator.next());
        }

        return sb.toString();
    }

    public static void balancedBracketsExample() {
        String brackets = "{[()]}";
        System.out.println("Balanced brackets: " + isBalancedBrackets(brackets));
        // Expected output: Balanced brackets: true
    }

    /**
     * Problem 22: Return true if all brackets are correctly matched and nested.
     * Each opening bracket must have a closing bracket of the same type,
     * and brackets must close in reverse order of opening.
     * Assume brackets is non-null and contains only ()[]{} characters.
     * An empty string is balanced.
     * Use a stack backed by java.util.ArrayDeque<Character> and a loop.
     * Useful methods to explore: push(), pop(), peek(), and isEmpty().
     * Aim for O(n) time and O(n) extra space. Do not use streams.
     * Examples:
     * "{[()]}" -> true
     * "()[]{}" -> true
     * "([)]" -> false (crossed pairs)
     * "((" -> false (unclosed brackets)
     * "" -> true
     */
    public static boolean isBalancedBrackets(String brackets) {
        Stack<Character> bracketHolder = new Stack<>();
        for(int i=0; i<brackets.length();i++){
            char currentChar = brackets.charAt(i);
            if(currentChar == '{' || currentChar == '[' || currentChar == '('){
                bracketHolder.add(brackets.charAt(i));
            } else if(brackets.charAt(i) == '}' || brackets.charAt(i) == ']' || brackets.charAt(i) == ')'){
                if(bracketHolder.isEmpty()) return false;

                char poppedChar = bracketHolder.pop();
                if ((poppedChar == '{' && currentChar != '}') ||
                        (poppedChar == '[' && currentChar != ']') ||
                        (poppedChar == '(' && currentChar != ')')) return false;
            }else {
                return false;
            }
        }

        return bracketHolder.isEmpty();
    }
}
