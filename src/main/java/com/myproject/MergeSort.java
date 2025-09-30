package com.myproject;

import java.util.Arrays;

public class MergeSort {
    private static final int CUTOFF = 10;

    public static void sort(int[] array) {
        int[] buffer = new int[array.length];
        mergeSort(array, buffer, 0, array.length - 1, 0);
        Metrics.saveToCSV("MergeSort");
        Metrics.reset();
    }

    private static void mergeSort(int[] array, int[] buffer, int left, int right, int depth) {
        if (right - left <= CUTOFF) {
            insertionSort(array, left, right);
            return;
        }

        if (left < right) {
            Metrics.enterRecursion();
            int middle = (left + right) >>> 1;

            mergeSort(array, buffer, left, middle, depth + 1);
            mergeSort(array, buffer, middle + 1, right, depth + 1);

            merge(array, buffer, left, middle, right);
            Metrics.exitRecursion();
        }
    }

    private static void merge(int[] array, int[] buffer, int left, int middle, int right) {
        System.arraycopy(array, left, buffer, left, right - left + 1);

        int i = left;
        int j = middle + 1;
        int k = left;

        while (i <= middle && j <= right) {
            Metrics.incrementComparisons();
            if (buffer[i] <= buffer[j]) {
                array[k++] = buffer[i++];
            } else {
                array[k++] = buffer[j++];
                Metrics.incrementSwaps();
            }
        }
        while (i <= middle) {
            array[k++] = buffer[i++];
        }
    }

    private static void insertionSort(int[] array, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= left) {
                Metrics.incrementComparisons();
                if (array[j] > key) {
                    array[j + 1] = array[j];
                    Metrics.incrementSwaps();
                    j--;
                } else {
                    break;
                }
            }
            array[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] nums = {12, 32, 43, 2, 3, 5, 1, 2, 20};
        System.out.println("Before: " + Arrays.toString(nums));
        MergeSort.sort(nums);
        System.out.println("After: " + Arrays.toString(nums));
    }
}
