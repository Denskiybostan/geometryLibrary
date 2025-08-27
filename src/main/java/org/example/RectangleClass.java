package org.example;

public class RectangleClass {
    private final double length;
    private final double width;

    public RectangleClass(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double area() {
        return  length * width;
    }

    public double perimeter() {
        return 2 * (length + width);
    }

}
