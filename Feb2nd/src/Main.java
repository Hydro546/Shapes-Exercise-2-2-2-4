public class Main {
    public static void main(String[] args) {
        //circle
        Circle c1 = new Circle(3.5);
        c1.setArea(c1.findArea());
        c1.setPerimeter(c1.findPerimeter());

        System.out.println("Circle");
        System.out.print("Circle Area: ");
        System.out.printf("%.2f\n", c1.getArea());
        System.out.print("Circle Perimeter: ");
        System.out.printf("%.2f\n", c1.getPerimeter());
        System.out.println(" ");

        //rectangle
        Rectangle r1 = new Rectangle(20,15);
        r1.setArea(r1.findArea());
        r1.setPerimeter(r1.findPerimeter());

        System.out.println("Rectangle");
        System.out.print("Rectangle Area: ");
        System.out.printf("%.2f\n", r1.getArea());
        System.out.print("Rectangle Perimeter: ");
        System.out.printf("%.2f\n", r1.getPerimeter());
        System.out.println(" ");

        //triangle
        Triangle t1 = new Triangle(2, 3, 4);

        t1.setArea(t1.findArea());
        t1.setPerimeter(t1.findPerimeter());

        System.out.println("Triangle");
        System.out.print("Triangle Area: ");
        System.out.printf("%.2f\n", t1.getArea());
        System.out.print("Triangle Perimeter: ");
        System.out.printf("%.2f\n", t1.getPerimeter());
    }
}
