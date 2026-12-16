package dsa.exercises.leetcode.arrays;

import java.util.Arrays;

public class CountEqualPairs {

    public static long countPairs(int[] arr) {
        long count = 0;
        Arrays.sort(arr);
        int i = 0;
        int n = arr.length;

        while (i < n - 1) {
            int j = i + 1;
            while (j < n && arr[j] == arr[i]) {
                j++;
            }

            long k = j - i;
            count += k * (k - 1) / 2;
            i = j;
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 3};

        System.out.println("Pairs with equal elements: " + countPairs(arr));
    }
}
