package dsa.algorithms.sorting;

import java.util.Arrays;

public class HeapSort {

    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            sink(arr, i, n);
        }

        for (int end = n - 1; end > 0; end--) {
            swap(arr, 0, end);
            sink(arr, 0, end);
        }
    }

    private static void sink(int[] arr, int k, int size) {
        while (2 * k + 1 < size) {
            int left = 2 * k + 1;
            int right = 2 * k + 2;
            int largerChild = left;

            if (right < size && arr[right] > arr[left]) {
                largerChild = right;
            }

            if (arr[k] >= arr[largerChild]) {
                break;
            }

            swap(arr, k, largerChild);
            k = largerChild;
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {4, 10, 3, 5, 1};

        System.out.println("Before: " + Arrays.toString(arr));
        sort(arr);
        System.out.println("After:  " + Arrays.toString(arr));
    }
}
