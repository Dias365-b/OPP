package models;

import java.util.ArrayList;

public class Shape {

    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point p) {
        points.add(p);
    }

    public double calculatePerimeter() {
        double sum = 0;
        for (int i = 0; i < points.size() - 1; i++) {
            sum = sum + points.get(i).distance(points.get(i + 1));
        }
        Point first = points.get(0);
        Point last = points.get(points.size() - 1);
        sum = sum + last.distance(first);

        return sum;
    }

    public double getAverageSide() {

        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        double longest = 0;
        for (int i = 0; i < points.size() - 1; i++) {
            double d = points.get(i).distance(points.get(i + 1));
            if (d > longest) {
                longest = d;
            }
        }
        Point first = points.get(0);
        Point last = points.get(points.size() - 1);
        double d = last.distance(first);
        if (d < longest) {
            longest = d;
        }

        return longest;
    }
}
