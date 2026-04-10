import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Scanner;

public class StudentFilter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> studentMarks = new HashMap<>();

        for (int i = 1; i <= 5; i++) {

            System.out.println("Enter student " + i + " name");
            String name = sc.nextLine();

            System.out.println("Enter " + name + "'s score");
            int marks = sc.nextInt();
            sc.nextLine(); // Clear newline from buffer

            studentMarks.put(name, marks);

        }

        for (Entry<String, Integer> entry : studentMarks.entrySet()) {

            if (entry.getValue() > 50) {
                System.out.println(entry.getKey() + " has scored " + entry.getValue());
            }

        }

        sc.close();
    }

}