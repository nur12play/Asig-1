package com.myproject;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClosestPairTest {

    @Test
    public void testSimpleCase() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(3, 4), // расстояние = 5
                new ClosestPair.Point(1, 1)  // ближайшая к (0,0), расстояние ~1.414
        };

        double result = ClosestPair.closestPair(points);
        assertEquals(Math.sqrt(2), result, 1e-6);
    }

    @Test
    public void testHorizontalPoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(1, 0),
                new ClosestPair.Point(2, 0),
                new ClosestPair.Point(5, 0)
        };

        double result = ClosestPair.closestPair(points);
        assertEquals(1.0, result, 1e-6); // минимальная дистанция между (1,0) и (2,0)
    }

    @Test
    public void testVerticalPoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 1),
                new ClosestPair.Point(0, 2),
                new ClosestPair.Point(0, 5)
        };

        double result = ClosestPair.closestPair(points);
        assertEquals(1.0, result, 1e-6); // минимальная дистанция между (0,1) и (0,2)
    }

    @Test
    public void testIdenticalPoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(2, 2),
                new ClosestPair.Point(2, 2),
                new ClosestPair.Point(5, 5)
        };

        double result = ClosestPair.closestPair(points);
        assertEquals(0.0, result, 1e-6); // одинаковые точки → расстояние = 0
    }
}
