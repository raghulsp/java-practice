package ConstructorAndMethods.ConstructorChaining;

public class Employee extends Person {

    private String department;

    public Employee() {
        this("Engineering");
        System.out.println("Employee(): no-arg constructor called");
    }

    public Employee(String department) {
        this("Unknown", 0, "Unknown City", department);
        System.out.println("Employee(department): one-arg constructor called");
    }

    public Employee(String name, int age, String city, String department) {
        super(name, age, city);
        this.department = department;
        System.out.println("Employee(name, age, city, department): full constructor called");
    }

    @Override
    public String toString() {
        return super.toString() + ", department=" + department + "]";
    }
}
