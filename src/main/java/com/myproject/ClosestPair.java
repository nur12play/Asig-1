package com.myproject;

import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {

    static class Point {
        double x, y;

        Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static double dist(Point p1, Point p2) {
        Metrics.incrementComparisons(); // считаем сравнение (расчёт дистанции)
        return Math.hypot(p1.x - p2.x, p1.y - p2.y);
    }

    public static double closestPair(Point[] points) {
        Point[] px = points.clone();
        Arrays.sort(px, Comparator.comparingDouble(p -> p.x));

        Point[] py = points.clone();
        Arrays.sort(py, Comparator.comparingDouble(p -> p.y));

        Metrics.enterRecursion();
        double result = closestUtil(px, py);
        Metrics.exitRecursion();

        return result;
    }

    private static double closestUtil(Point[] px, Point[] py) {
        int n = px.length;

        if (n <= 3) {
            double minDist = Double.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    minDist = Math.min(minDist, dist(px[i], px[j]));
                }
            }
            return minDist;
        }

        int mid = n / 2;
        Point midPoint = px[mid];

        Point[] pxLeft = Arrays.copyOfRange(px, 0, mid);
        Point[] pxRight = Arrays.copyOfRange(px, mid, n);

        Point[] pyLeft = Arrays.stream(py).filter(p -> p.x <= midPoint.x).toArray(Point[]::new);
        Point[] pyRight = Arrays.stream(py).filter(p -> p.x > midPoint.x).toArray(Point[]::new);

        Metrics.enterRecursion();
        double dl = closestUtil(pxLeft, pyLeft);
        Metrics.exitRecursion();

        Metrics.enterRecursion();
        double dr = closestUtil(pxRight, pyRight);
        Metrics.exitRecursion();


        double d = Math.min(dl, dr);

        Point[] strip = Arrays.stream(py).filter(p -> Math.abs(p.x - midPoint.x) < d).toArray(Point[]::new);

        double minStrip = d;
        for (int i = 0; i < strip.length; i++) {
            for (int j = i + 1; j < strip.length && (strip[j].y - strip[i].y) < minStrip; j++) {
                minStrip = Math.min(minStrip, dist(strip[i], strip[j]));
            }
        }

        return Math.min(d, minStrip);
    }

    public static void main(String[] args) {
        Point[] points = {
                new Point(2.1, 3.4),
                new Point(12.5, 30.7),
                new Point(40.3, 50.2),
                new Point(5.0, 1.0),
                new Point(12.0, 10.0),
                new Point(3.0, 4.0)
        };

        double minDist = closestPair(points);
        System.out.printf("Минимальное расстояние между точками: %.4f\n", minDist);

        Metrics.saveToCSV("ClosestPair");
        Metrics.reset();
    }
}
