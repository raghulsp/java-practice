public class BuySellStock {

    public static void main(String[] args) {

        int[] prices = { 9, 2, 3, 6, 8, 5, 4, 1, 99, 979889 };

        System.out.println("Maximum profit is: " + findMaxProfit(prices));

    }

    public static int findMaxProfit(int[] prices) {

        int min_price = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < min_price) {
                min_price = price;
            } else if (price - min_price > maxProfit) {
                maxProfit = price - min_price;
            }
        }

        return maxProfit;

    }

}
