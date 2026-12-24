import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ADVANCED ALGO: ONE PROBLEM, THREE APPROACHES
 *
 * Problem: Minimum coin change.
 * Given coin denominations and a target amount, use the fewest coins whose
 * values add up to the amount. You have unlimited copies of every coin.
 * The order of the coins does not matter.
 *
 * Example: coins = [1, 3, 4], amount = 6.
 * Answer: [3, 3], using 2 coins.
 * [4, 1, 1] also makes 6, but uses 3 coins, so it is not optimal.
 *
 * Inputs: a non-null array of positive denominations and a nonnegative amount.
 * An empty array is allowed. Methods do not modify the input array.
 * Results: a list of chosen coins; an empty list for amount 0; null when the
 * method cannot make the amount. Greedy can fail even when a solution exists!
 * These are learning implementations for small amounts that fit in memory.
 *
 * Read the methods in order: greedy -> backtracking -> dynamic programming.
 * Run main() to compare their answers.
 */
public class AdvancedAlgo {

    public static void main(String[] args) {
        int[] coins = {1, 3, 4};
        int amount = 6;

        System.out.println("Problem: make " + amount + " using " + Arrays.toString(coins));
        printResult("Greedy", greedy(coins, amount));
        printResult("Backtracking", backtracking(coins, amount));
        printResult("Dynamic programming", dynamicProgramming(coins, amount));
        // Expected:
        // Greedy: [4, 1, 1] (3 coins)
        // Backtracking: [3, 3] (2 coins)
        // Dynamic programming: [3, 3] (2 coins)

        System.out.println("\nGreedy can also miss a possible solution:");
        int[] otherCoins = {3, 4};
        printResult("Greedy for 6 with [3, 4]", greedy(otherCoins, 6));
        printResult("DP for 6 with [3, 4]", dynamicProgramming(otherCoins, 6));
        // Greedy takes 4, leaves 2, and gets stuck. DP finds [3, 3].
    }

    /**
     * 1. GREEDY: choose the largest coin that fits, then repeat.
     *
     * Walkthrough for [1, 3, 4], amount 6:
     *   Take 4 -> remaining 2.
     *   Take 1 -> remaining 1.
     *   Take 1 -> remaining 0. Result: 3 coins.
     *
     * Greedy commits to each choice and never revisits it. The largest coin
     * feels helpful now, but can leave an awkward remainder. This is a
     * heuristic for arbitrary denominations, NOT a general optimal solution.
     * Use greedy for exact answers only when you can prove its choices safe
     * for the particular problem or denomination system.
     *
     * With n denominations and k selected coins:
     * Time: O(n log n + k); space: O(n + k), including the result and clone.
     */
    public static List<Integer> greedy(int[] coins, int amount) {
        validate(coins, amount);
        int[] sorted = coins.clone();
        Arrays.sort(sorted);
        List<Integer> result = new ArrayList<>();

        for (int i = sorted.length - 1; i >= 0; i--) {
            while (amount >= sorted[i]) {
                result.add(sorted[i]);
                amount -= sorted[i];
            }
        }

        return amount == 0 ? result : null;
    }

    /**
     * 2. BACKTRACKING: try a choice, explore it, then undo the choice.
     *
     * Keep both a current path and the best complete answer found so far.
     * At remaining == 0, the current path is a valid answer. Save a copy
     * if it uses fewer coins than the previous best answer.
     *
     * Examples of branches for amount 6:
     *   [1, 1, 1, 1, 1, 1] -> valid, 6 coins.
     *   [1, 1, 4]          -> valid, 3 coins; replace the best.
     *   [3, 3]             -> valid, 2 coins; replace the best.
     *   [4]               -> remaining 2; cannot finish using 4 or larger.
     *
     * Passing the same index allows reuse of a coin. Never going to an earlier
     * index avoids trying every ordering, such as both [1, 1, 4] and [4, 1, 1].
     * Pruning: if the unfinished path already has as many coins as our best
     * answer, adding more coins cannot improve it, so stop that branch.
     *
     * Correct because we explore every combination that could improve the best.
     * Let d = amount / smallest denomination (maximum recursion depth).
     * Time: exponential in the worst case; a loose bound is O((n + 1)^(d + 1)).
     * Space: O(d) for recursion, the current path, and the best answer.
     * Large amounts can exhaust the call stack; use DP for larger examples.
     */
    public static List<Integer> backtracking(int[] coins, int amount) {
        validate(coins, amount);
        BestAnswer best = new BestAnswer();
        search(coins, amount, 0, new ArrayList<>(), best);
        return best.coins;
    }

    private static void search(int[] coins, int remaining, int start,
                               List<Integer> path, BestAnswer best) {
        if (remaining == 0) {
            if (best.coins == null || path.size() < best.coins.size()) {
                // Copy: path will change as recursion continues.
                best.coins = new ArrayList<>(path);
            }
            return;
        }
        if (best.coins != null && path.size() >= best.coins.size()) {
            return;
        }

        for (int i = start; i < coins.length; i++) {
            if (coins[i] > remaining) {
                continue;
            }
            path.add(coins[i]);                         // CHOOSE
            search(coins, remaining - coins[i], i, path, best); // EXPLORE
            path.remove(path.size() - 1);               // UNDO
        }
    }

    private static class BestAnswer {
        private List<Integer> coins;
    }

    /**
     * 3. DYNAMIC PROGRAMMING: solve smaller amounts once and reuse the answers.
     *
     * State: dp[a] = the minimum number of coins needed to make amount a.
     * Base case: dp[0] = 0, because making zero requires no coins.
     * Unreachable states start at -1 (meaning "no solution yet").
     *
     * Transition: consider each possible last coin c, where c <= a.
     * If a - c is reachable, a candidate answer is dp[a - c] + 1.
     * Keep the smallest candidate across all possible last coins.
     *
     * For [1, 3, 4]:
     *   amount a:  0  1  2  3  4  5  6
     *   dp[a]:     0  1  2  1  1  2  2
     *
     * At a = 6:
     *   last coin 1 -> dp[5] + 1 = 3
     *   last coin 3 -> dp[3] + 1 = 2  <- best
     *   last coin 4 -> dp[2] + 1 = 3
     *
     * Why correct? Every valid answer has a last coin. Removing it leaves a
     * smaller amount. We already know the best answer for that smaller amount,
     * so checking every possible last coin finds the best answer for a.
     * Positive coins ensure those smaller states are computed first.
     *
     * chosenCoin[a] remembers the winning last coin so we can reconstruct
     * actual coins, instead of returning only their count.
     *
     * Time: O(n * amount); space: O(amount), including reconstruction.
     * This is pseudo-polynomial: it depends on the numeric amount, not merely
     * the number of digits used to represent it.
     */
    public static List<Integer> dynamicProgramming(int[] coins, int amount) {
        validate(coins, amount);
        int[] dp = new int[amount + 1];
        int[] chosenCoin = new int[amount + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a && dp[a - coin] != -1) {
                    int candidate = dp[a - coin] + 1;
                    if (dp[a] == -1 || candidate < dp[a]) {
                        dp[a] = candidate;
                        chosenCoin[a] = coin;
                    }
                }
            }
        }

        if (dp[amount] == -1) {
            return null;
        }
        List<Integer> result = new ArrayList<>();
        for (int remaining = amount; remaining > 0; ) {
            int coin = chosenCoin[remaining];
            result.add(coin);
            remaining -= coin;
        }
        return result;
    }

    private static void validate(int[] coins, int amount) {
        if (coins == null || amount < 0) {
            throw new IllegalArgumentException("Use non-null coins and a nonnegative amount.");
        }
        for (int coin : coins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("Every coin denomination must be positive.");
            }
        }
    }

    private static void printResult(String name, List<Integer> coins) {
        System.out.println(name + ": " + (coins == null
                ? "no combination found"
                : coins + " (" + coins.size() + " coins)"));
    }
}
