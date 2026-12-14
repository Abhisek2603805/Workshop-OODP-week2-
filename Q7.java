
package week2;

public class Q7 {

    abstract static class Shape {
        abstract double area();
    }

    static class Circle extends Shape {
        double radius = 5;

        @Override
        double area() {
            return 3.14 * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        double length = 10;
        double width = 5;

        @Override
        double area() {
            return length * width;
        }
    }

    public static void main(String[] args) {

        Circle c = new Circle();
        Rectangle r = new Rectangle();

        System.out.println("Circle area: " + c.area());
        System.out.println("Rectangle area: " + r.area());
    }
}
