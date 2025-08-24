abstract class Shape {
    private String name;

    public Shape(String name) {
        if(name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Shape name cannot be empty");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void draw();
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Circle");
        if(radius <= 0) throw new IllegalArgumentException("Radius must be positive");
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing " + getName() + " with radius " + radius);
    }
}

class Square extends Shape {
    private double side;

    public Square(double side) {
        super("Square");
        if(side <= 0) throw new IllegalArgumentException("Side must be positive");
        this.side = side;
    }

    @Override
    public void draw() {
        System.out.println("Drawing " + getName() + " with side " + side);
    }
}

class Triangle extends Shape {
    private double base, height;

    public Triangle(double base, double height) {
        super("Triangle");
        if(base <= 0 || height <= 0) throw new IllegalArgumentException("Dimensions must be positive");
        this.base = base;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing " + getName() + " with base " + base + " and height " + height);
    }
}

public class ShapeDrawer {
    public static void main(String[] args) {
        try {
            Shape[] shapes = {
                    new Circle(5),
                    new Square(4),
                    new Triangle(3, 6)
            };

            for (Shape s : shapes) {
                s.draw(); // Polymorphism
            }
        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

