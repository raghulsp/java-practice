package ConstructorAndMethods;

import ConstructorAndMethods.ConstructorChaining.Employee;
import ConstructorAndMethods.ConstructorChaining.Person;
import ConstructorAndMethods.Overloading.Calculator;
import ConstructorAndMethods.Overriding.Animal;
import ConstructorAndMethods.Overriding.Cat;
import ConstructorAndMethods.Overriding.Dog;

public class ConstructorAndMethodsMain {

    public static void main(String[] args) {

        System.out.println("=== Constructor Chaining (this()) ===");
        Person person = new Person();
        System.out.println(person);

        System.out.println("\n=== Constructor Chaining (this() + super()) ===");
        Employee employee = new Employee();
        System.out.println(employee);

        System.out.println("\n=== Method Overloading (compile-time) ===");
        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3));
        System.out.println(calc.add(2.5, 3.5));
        System.out.println(calc.add(1, 2, 3));
        System.out.println(calc.add("Hello ", "World"));

        System.out.println("\n=== Method Overriding (runtime) ===");
        Animal animal = new Animal();
        Animal dog    = new Dog();
        Animal cat    = new Cat();

        animal.speak();
        dog.speak();
        cat.speak();

        System.out.println("--- eat() ---");
        animal.eat();
        dog.eat();   // not overridden, uses Animal's
        cat.eat();   // overridden in Cat
    }
}
