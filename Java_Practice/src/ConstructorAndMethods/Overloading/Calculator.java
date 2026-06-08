package ConstructorAndMethods.Overloading;

// Same method name, different parameter types or counts — resolved at COMPILE time
public class Calculator {

    public int add(int a, int b) {
        System.out.println("add(int, int)");
        return a + b;
    }

    public double add(double a, double b) {
        System.out.println("add(double, double)");
        return a + b;
    }

    public int add(int a, int b, int c) {
        System.out.println("add(int, int, int)");
        return a + b + c;
    }

    public String add(String a, String b) {
        System.out.println("add(String, String)");
        return a + b;
    }
}
