package org.example;

public class ShapeComparator {

    public static boolean compareArea(Shape s1, Shape s2) {
        if (s1.area() == s2.area()) {
            return true;
        } else {
            return false;
        }
    }
    public static boolean comparePerimeter(Shape s1, Shape s2) {
        if (s1.perimeter() == s2.perimeter()) {
            return true;
        } else {
            return false;
        }
    }
}
