import java.util.Arrays;

public class SearchRange {
    public static int[] searchRange(int[] nums, int target) {
        int [] res =  {-1 ,-1};
        for(int i = 0 ; i< nums.length ; i++){
            if(nums[i] == target){
               if(res[0] == -1){
                   res[0] = i;
               }
               res[1] = i;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(searchRange(new int[]{1, 3, 5, 5, 6}, 5)));
    }
}
