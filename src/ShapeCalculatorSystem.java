abstract class Shape {
    public abstract double getArea();
    public abstract double getPerimeter();

    public void scale(double factor) {
        // Method ini akan dioverride di child
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public double getRadius() { return radius; }

    @Override
    public void scale(double factor) {
        radius *= factor;
    }

    @Override
    public String toString() {
        return "Circle";
    }
}

class Rectangle extends Shape {
    protected double length;
    protected double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public double getPerimeter() {
        return 2 * (length + width);
    }

    @Override
    public void scale(double factor) {
        length *= factor;
        width *= factor;
    }

    @Override
    public String toString() {
        return "Rectangle";
    }
}

class Square extends Rectangle {
    public Square(double side) {
        super(side, side);
    }

    @Override
    public void scale(double factor) {
        length *= factor;
        width = length; // Pastikan tetap bujur sangkar
    }

    @Override
    public String toString() {
        return "Square";
    }
}

class Triangle extends Shape {
    private double base;
    private double height;
    private double sideA, sideB, sideC;

    // Simple (dengan anggap segitiga siku2)
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
        this.sideA = base;
        this.sideB = height;
        this.sideC = Math.sqrt(base * base + height * height);
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public double getPerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public void scale(double factor) {
        base *= factor;
        height *= factor;
        sideA = base;
        sideB = height;
        sideC = Math.sqrt(base * base + height * height);
    }

    @Override
    public String toString() {
        return "Triangle";
    }
}

public class ShapeCalculatorSystem {
    public static void main(String[] args) {

        System.out.println("=== SHAPE CALCULATOR SYSTEM ===\n");

        // Latihan 1
        Circle c = new Circle(7);
        Rectangle r = new Rectangle(10, 5);
        Triangle t = new Triangle(6, 8);

        System.out.printf("Circle: Area = %.2f, Perimeter = %.2f%n",
                c.getArea(), c.getPerimeter());
        System.out.printf("Rectangle: Area = %.2f, Perimeter = %.2f%n",
                r.getArea(), r.getPerimeter());
        System.out.printf("Triangle: Area = %.2f, Perimeter = %.2f%n%n",
                t.getArea(), t.getPerimeter());

        // Latihan 2
        Square s = new Square(8);
        System.out.printf("Square: Area = %.2f, Perimeter = %.2f%n%n",
                s.getArea(), s.getPerimeter());

        // Latihan 3
        Shape biggest = getBiggerShape(c, r);
        biggest = getBiggerShape(biggest, t);
        biggest = getBiggerShape(biggest, s);

        System.out.println(biggest.toString() + " memiliki area terbesar: "
                + String.format("%.2f", biggest.getArea()) + "\n");

        // Latihan 4
        System.out.println("Original Circle area: "
                + String.format("%.2f", c.getArea()));

        c.scale(2);
        System.out.println("Scaled Circle area: "
                + String.format("%.2f", c.getArea()));
        System.out.println("Scale factor: 2.0\n");

        // Scale rectangle
        r.scale(0.5);

        // Latihan 5
        Shape[] shapes = {c, r, t, s};
        double totalArea = 0;
        for (Shape sh : shapes) {
            totalArea += sh.getArea();
        }

        System.out.println("Total area dari semua shapes: "
                + String.format("%.2f", totalArea));
    }

    private static Shape getBiggerShape(Shape a, Shape b) {
        return (a.getArea() > b.getArea()) ? a : b;
    }
}
