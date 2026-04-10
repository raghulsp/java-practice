public class MoveZeroes {

    public static void main(String[] args) {

        int[] nums = { 0, 1, 0, 3, 12 };
        moveZeroes(nums);

        for (int num : nums) {
            System.out.print(num + " ");
        }

    }

    public static void moveZeroes(int[] nums) {
        int insertPosition = 0;

        for (int i = 0; i < nums.length; i++) {
            boolean isNonZero = nums[i] != 0;

            if (isNonZero) {
                nums[insertPosition] = nums[i];
                insertPosition++;
            }
        }

        for (int i = insertPosition; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

}
