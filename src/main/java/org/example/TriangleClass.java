package org.example;

public class TriangleClass {

    private final double A;
    private final double B;
    private final double C;

    public TriangleClass(double a, double b, double c) {
        A = a;
        B = b;
        C = c;
    }

    public double perimeter(){
        return (A + B + C);
    }

    public double area() {
        double s = (A+B+C)/2;
        double area = Math.sqrt(s * (s - A) * (s - B) * (s - C));
        return area;
    }
}
