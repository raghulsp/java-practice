public class NumberFormat {

    public static void main(String[] args) {
        String[] arr = { "7", "^", "4", "*", "5" };
        int sum = 0;

        for (String element : arr) {
            try {
                int num = Integer.parseInt(element);
                sum = sum + num;
            } catch (NumberFormatException e) {

            }
        }

        System.out.println(sum);

    }
}