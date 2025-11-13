public class PlusOne {
    public static int[] plusOne(int [] nums){
        int n = nums.length;
        for(int i = n-1; i >= 0; i--){
            if(nums[i] < 9){
                nums[i]++;
                return nums;
            }
            nums[i] = 0;
        }
        int [] newNums = new int [n+1];
        newNums[0] = 1;
        return newNums;
    }

    public static void main(String[] args) {
        int [] nums = {3,3,9};
        int [] result = plusOne(nums);
        for(int i = 0; i < result.length; i++){
            System.out.print(result[i] + " ");
        }
    }
}
