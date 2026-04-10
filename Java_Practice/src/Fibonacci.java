import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        System.out.println("Enter the number of terms: ");
        Scanner sc = new Scanner(System.in);
        int terms = sc.nextInt();

        // int first = 0;
        // int second = 1;
        // int next;

        // // System.out.println(first);
        // // System.out.println(second);

        // for (int i = 1; i <= terms; i++) {
        // System.out.println(first);
        // next = first + second;
        // first = second;
        // second = next;
        // }

        int first = 0;
        int second = 1;
        int next;

        for (int i = 1; i <= terms; i++) {
            System.out.println(first);
            next = first + second;
            first = second;
            second = next;
        }

        sc.close();

    }
}
