package dsa.algorithms.dp;

import java.util.HashMap;
import java.util.Map;

public class Fibonacci {

    public static long memoization(int n) {
        return memoization(n, new HashMap<>());
    }

    private static long memoization(int n, Map<Integer, Long> cache) {
        if (n <= 1) {
            return n;
        }
        if (cache.containsKey(n)) {
            return cache.get(n);
        }

        long result = memoization(n - 1, cache) + memoization(n - 2, cache);
        cache.put(n, result);
        return result;
    }

    public static long tabulation(int n) {
        if (n <= 1) {
            return n;
        }

        long[] dp = new long[n + 1];
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    public static long optimized(int n) {
        if (n <= 1) {
            return n;
        }

        long prev2 = 0;
        long prev1 = 1;

        for (int i = 2; i <= n; i++) {
            long current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    public static void main(String[] args) {
        int n = 20;

        System.out.println("Memoization: " + memoization(n));
        System.out.println("Tabulation:  " + tabulation(n));
        System.out.println("Optimized:   " + optimized(n));
    }
}
