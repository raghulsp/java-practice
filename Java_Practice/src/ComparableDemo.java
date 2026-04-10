import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Student implements Comparable to define its natural ordering (by marks)
class Student implements Comparable<Student> {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {
        return this.marks - other.marks; // ascending by marks
    }

    @Override
    public String toString() {
        return name + "(" + marks + ")";
    }
}

public class ComparableDemo {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Alice", 85));
        students.add(new Student("Bob", 72));
        students.add(new Student("Charlie", 90));
        students.add(new Student("Diana", 68));

        System.out.println("Before sorting: " + students);
        Collections.sort(students); // uses compareTo internally
        System.out.println("After sorting by marks: " + students);
    }
}
