package com.myproject;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MergeSortTest {
    @Test
    public void testMergeSort() {
        int[] arr = {5, 2, 9, 1, 3};
        int[] expected = {1, 2, 3, 5, 9};
        MergeSort.sort(arr);
        assertArrayEquals(expected, arr);
    }
}
