import java.util.Arrays;

public class MoveZeros {
    public static int[] moveZeros(int[] nums) {
        int left = 0;
        for(int num : nums) {
            if(num != 0) {
                nums[left++] = num;

            }

        }
        while(left < nums.length) {
            nums[left++] = 0;

        }
        return nums;
    }
    public static void main(String[] args) {
         int[] nums = {0, 1, 0, 3, 12};
        System.out.println(Arrays.toString(moveZeros(nums)));
    }
}
