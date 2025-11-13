public class RemoveDuplicate {
    public static int  removeDuplicate(int[] nums){
        int n = nums.length;
        int i =0;
        for(int j= 1 ; j<n ;j++){
            if(nums[j] != nums[i]){
                i++;
                nums[i] = nums[j];
            }

        }
        return i+1;
    }
    public static void main(String[] args) {
         int[] nums = {1,1,2,2,3,3,4};
        int k = removeDuplicate(nums);

        System.out.println("Number of unique elements: " + k);
        System.out.print("Modified array: ");

        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }


    }
}
