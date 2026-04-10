public class BinarySearchh {

    public static void main(String[] args) {

        int[] nums = { 2, 5, 7, 9, 10, 14, 18 };

        System.out.println(search(nums, 18));

    }

    public static int search(int[] nums, int numberToFind) {

        int lowIndex = 0;
        int highIndex = nums.length - 1;

        while (lowIndex <= highIndex) {
            int middlePosition = (lowIndex + highIndex) / 2;
            int middleNumber = nums[middlePosition];

            if (numberToFind == middleNumber) {
                return middlePosition;
            }

            if (numberToFind < middleNumber) {
                highIndex = middlePosition - 1;
            } else {
                lowIndex = middlePosition + 1;
            }
        }

        return -1;

    }

}
