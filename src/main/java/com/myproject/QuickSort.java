package com.myproject;

import java.util.Arrays;

public class QuickSort {

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            Metrics.enterRecursion();
            quickSort(arr, low, pivotIndex - 1);
            Metrics.exitRecursion();

            Metrics.enterRecursion();
            quickSort(arr, pivotIndex + 1, high);
            Metrics.exitRecursion();
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            Metrics.incrementComparisons();
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);

        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        Metrics.incrementSwaps();
    }


    public static void main(String[] args) {
        int[] arr = {9, 4, 8, 3, 1, 2, 5};

        System.out.println("До сортировки: " + Arrays.toString(arr));
        quickSort(arr, 0, arr.length - 1);
        System.out.println("После сортировки: " + Arrays.toString(arr));
        Metrics.saveToCSV("QuickSort");
        Metrics.reset();
    }
}
