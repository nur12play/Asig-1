package com.myproject;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int n = 10;
        int[] arr = new Random().ints(n, 0, 100).toArray();

        System.out.println("Оригинальный массив:");
        System.out.println(Arrays.toString(arr));

        // MergeSort
        System.out.println("\nMergeSort");
        int[] copy1 = arr.clone();
        MergeSort.sort(copy1);
        System.out.println("После MergeSort: " + Arrays.toString(copy1));
        Metrics.saveToCSV("MergeSort");
        Metrics.reset();

        // QuickSort
        System.out.println("\nQuickSort");
        int[] copy2 = arr.clone();
        QuickSort.quickSort(copy2, 0, copy2.length - 1);
        System.out.println("После QuickSort: " + Arrays.toString(copy2));
        Metrics.saveToCSV("QuickSort");
        Metrics.reset();

        // Select
        System.out.println("\nDeterministic Select");
        int k = 4;
        int kth = Select.deterministicSelect(arr.clone(), k);
        System.out.println(k + "-й по величине элемент: " + kth);
        Metrics.saveToCSV("DeterministicSelect");
        Metrics.reset();

        // Closest Pair
        System.out.println("\n=== Closest Pair ===");
        ClosestPair.Point[] points = {
                new ClosestPair.Point(2.1, 3.4),
                new ClosestPair.Point(12.5, 30.7),
                new ClosestPair.Point(40.3, 50.2),
                new ClosestPair.Point(5.0, 1.0),
                new ClosestPair.Point(12.0, 10.0),
                new ClosestPair.Point(3.0, 4.0)
        };
        double closest = ClosestPair.closestPair(points);
        System.out.printf("Минимальное расстояние между точками: %.4f\n", closest);
        Metrics.saveToCSV("ClosestPair");
        Metrics.reset();

        System.out.println("\n✅ Все результаты сохранены в metrics.csv");
    }
}
