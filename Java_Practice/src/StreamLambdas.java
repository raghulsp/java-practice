import java.util.Random;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;

public class StreamLambdas {

    public static void main(String[] args) {

        // IntBinaryOperator intBinaryOperator = (int x, int y) -> {
        // Random random = new Random();
        // int randomNumber = random.nextInt(50);
        // return randomNumber + x + y;
        // };

        // System.out.println(intBinaryOperator.applyAsInt(87, 13));

        Function<Integer, String> function = (age) -> {
            return "Age is: " + String.valueOf(age) + " Dixit";
        };

        System.out.println(function.apply(45));

    }
}
