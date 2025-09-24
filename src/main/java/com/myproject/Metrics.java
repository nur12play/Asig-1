package com.myproject;

import java.io.FileWriter;
import java.io.IOException;

public class Metrics {
    private static long comparisons = 0;
    private static long swaps = 0;
    private static long recursionDepth = 0;
    private static long maxDepth = 0;

    public static void incrementComparisons() {
        comparisons++;
    }

    public static void incrementSwaps() {
        swaps++;
    }

    public static void enterRecursion() {
        recursionDepth++;
        if (recursionDepth > maxDepth) {
            maxDepth = recursionDepth;
        }
    }

    public static void exitRecursion() {
        recursionDepth--;
    }

    public static void saveToCSV(String algorithmName) {
        try (FileWriter writer = new FileWriter("metrics.csv", true)) {
            writer.append(algorithmName).append(",")
                    .append(String.valueOf(comparisons)).append(",")
                    .append(String.valueOf(swaps)).append(",")
                    .append(String.valueOf(maxDepth)).append("\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void reset() {
        comparisons = 0;
        swaps = 0;
        recursionDepth = 0;
        maxDepth = 0;
    }
}
