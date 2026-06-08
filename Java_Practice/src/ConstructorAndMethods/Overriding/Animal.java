package ConstructorAndMethods.Overriding;

// Same method name, same signature — resolved at RUNTIME based on actual object type
public class Animal {

    public void speak() {
        System.out.println("Animal makes a sound");
    }

    public void eat() {
        System.out.println("Animal eats food");
    }
}
