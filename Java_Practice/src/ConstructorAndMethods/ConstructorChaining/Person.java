package ConstructorAndMethods.ConstructorChaining;

public class Person {

    private String name;
    private int age;
    private String city;

    public Person() {
        this("Unknown", 0);
        System.out.println("Person(): no-arg constructor called");
    }

    public Person(String name, int age) {
        this(name, age, "Unknown City");
        System.out.println("Person(name, age): two-arg constructor called");
    }

    public Person(String name, int age, String city) {
        this.name = name;
        this.age  = age;
        this.city = city;
        System.out.println("Person(name, age, city): three-arg constructor called");
    }

    @Override
    public String toString() {
        return "Person[name=" + name + ", age=" + age + ", city=" + city + "]";
    }
}
