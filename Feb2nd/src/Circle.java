public class Circle extends Shape{

    private double radius;

    public Circle() {
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle(double perimeter, double area, double radius) {
        this.perimeter = perimeter;
        this.area = area;
        this.radius = radius;
    }

    public double findPerimeter() {
        return 2 * Math.PI * radius;
    }

    public double findArea() {
        return Math.PI * Math.pow(radius, 2);
    }
}
