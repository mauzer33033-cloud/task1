package models;

import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private final ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point){
        points.add(point);
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        double perimetr = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            perimetr += current.distance(next);
        }
        return perimetr;
    }

    // getAverageSide()
    public double getAverageSide() {
        if (points.size() < 2) return 0;
        return calculatePerimeter() / points.size();
    }

    // getLongestSide()
    public double getLongestSide() {
        double longest = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            longest = Math.max(longest, current.distance(next));
        }
        return longest;
    }
}