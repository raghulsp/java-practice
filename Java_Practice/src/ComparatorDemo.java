import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + "(age=" + age + ", salary=" + salary + ")";
    }
}

public class ComparatorDemo {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Alice", 30, 75000));
        employees.add(new Employee("Bob", 25, 50000));
        employees.add(new Employee("Charlie", 35, 90000));
        employees.add(new Employee("Diana", 28, 60000));

        // Sort by name
        Comparator<Employee> byName = new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return e1.name.compareTo(e2.name);
            }
        };

        // Sort by age
        Comparator<Employee> byAge = new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return e1.age - e2.age;
            }
        };

        // Sort by salary descending (lambda)
        Comparator<Employee> bySalaryDesc = (e1, e2) -> Double.compare(e2.salary, e1.salary);

        System.out.println("Original:           " + employees);

        Collections.sort(employees, byName);
        System.out.println("Sorted by name:     " + employees);

        Collections.sort(employees, byAge);
        System.out.println("Sorted by age:      " + employees);

        Collections.sort(employees, bySalaryDesc);
        System.out.println("Sorted by salary desc: " + employees);
    }
}
