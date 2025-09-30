package com.myproject;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SelectTest {

    @Test
    public void testDeterministicSelectMiddle() {
        int[] arr = {9, 4, 8, 3, 1, 2, 5};
        int result = Select.deterministicSelect(arr, 4); // 4-й наименьший
        assertEquals(4, result); // Отсортированный массив: [1,2,3,4,5,8,9]
    }

    @Test
    public void testDeterministicSelectSmallest() {
        int[] arr = {7, 10, 4, 3, 20, 15};
        int result = Select.deterministicSelect(arr, 1); // 1-й наименьший
        assertEquals(3, result);
    }

    @Test
    public void testDeterministicSelectLargest() {
        int[] arr = {7, 10, 4, 3, 20, 15};
        int result = Select.deterministicSelect(arr, 6); // 6-й (последний)
        assertEquals(20, result);
    }

    @Test
    public void testDeterministicSelectInvalidK() {
        int[] arr = {5, 6, 7};
        assertThrows(IllegalArgumentException.class, () -> {
            Select.deterministicSelect(arr, 0); // вне диапазона
        });
    }
}
