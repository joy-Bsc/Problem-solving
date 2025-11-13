import java.util.Arrays;

public class MoveZeros {
    public  static void moveZeros(int[] nums){
        int insertPosition = 0;
        for(int num : nums){
            if(num != 0){
                nums[insertPosition++] = num;
            }
        }
        while(insertPosition < nums.length){
            nums[insertPosition++] = 0;
        }
    }
    public static void main(String[] args) {
        int[] nums = {0,1,0,3,12};
        moveZeros(nums);
        System.out.println(Arrays.toString(nums));
    }
}
