package OOPS.Polymorphism;

public class Shape {

    public double area() {
        return 0;
    }

    public void printArea() {
        System.out.println(getClass().getSimpleName() + " area = " + area());
    }
}
