class InvalidShapeException extends Exception {
    public InvalidShapeException(String message) {
        super(message);
    }
}

abstract class Shape {
    public abstract double calculateArea();
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) throws InvalidShapeException {
        if (radius < 0) throw new InvalidShapeException("Radius cannot be negative!");
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double length, width;

    public Rectangle(double length, double width) throws InvalidShapeException {
        if (length < 0 || width < 0) throw new InvalidShapeException("Dimensions cannot be negative!");
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

public class AbstarctShapeClass {
    public static void main(String[] args) {
        try {
            Shape circle = new Circle(5);
            Shape rectangle = new Rectangle(4, 6);

            System.out.println("Circle Area: " + circle.calculateArea());
            System.out.println("Rectangle Area: " + rectangle.calculateArea());
        } catch (InvalidShapeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

