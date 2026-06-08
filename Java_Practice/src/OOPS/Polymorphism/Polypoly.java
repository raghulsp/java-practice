package OOPS.Polymorphism;

public class Polypoly {

    public static void makeSound(Animal animal) {
    animal.makeSound();
}

public static void main(String[] args) {
    Dog dog = new Dog();
    makeSound(dog);
}

}

class Animal {
    public void makeSound() {}
}

class Dog extends Animal {
    @Override public void makeSound() { System.out.println("Woof!"); }
}

class Cat extends Animal {
    @Override public void makeSound() { System.out.println("Meow!"); }
}

class Cow extends Animal {
    @Override public void makeSound() { System.out.println("Moo!"); }
}

// One unified call — works for any animal, present or future

