package oopds;

import java.util.List;

/**
 * Demonstrates OOP polymorphism and interface contracts across geometric shapes.
 */
public class ShapeHierarchy {

    public interface Shape {
        double area();
        double perimeter();
    }

    public static class Circle implements Shape {
        private final double radius;

        public Circle(double radius) {
            if (radius <= 0) throw new IllegalArgumentException("Radius must be positive.");
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }

        @Override
        public double perimeter() {
            return 2 * Math.PI * radius;
        }
    }

    public static class Rectangle implements Shape {
        private final double width;
        private final double height;

        public Rectangle(double width, double height) {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Dimensions must be positive.");
            }
            this.width = width;
            this.height = height;
        }

        @Override
        public double area() {
            return width * height;
        }

        @Override
        public double perimeter() {
            return 2 * (width + height);
        }
    }

    public static class Triangle implements Shape {
        private final double a;
        private final double b;
        private final double c;

        public Triangle(double a, double b, double c) {
            if (a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a) {
                throw new IllegalArgumentException("Invalid triangle side lengths.");
            }
            this.a = a;
            this.b = b;
            this.c = c;
        }

        @Override
        public double area() {
            double s = perimeter() / 2.0;
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }

        @Override
        public double perimeter() {
            return a + b + c;
        }
    }

    public static double totalArea(List<Shape> shapes) {
        return shapes.stream().mapToDouble(Shape::area).sum();
    }

    public static void main(String[] args) {
        List<Shape> shapes = List.of(new Circle(3), new Rectangle(4, 5), new Triangle(3, 4, 5));
        System.out.printf("Total area: %.2f%n", totalArea(shapes));
    }
}
