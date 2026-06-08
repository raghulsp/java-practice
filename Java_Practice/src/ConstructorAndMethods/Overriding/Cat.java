package ConstructorAndMethods.Overriding;

public class Cat extends Animal {

    @Override
    public void speak() {
        System.out.println("Cat meows: Meow!");
    }

    @Override
    public void eat() {
        System.out.println("Cat eats fish");
    }
}
