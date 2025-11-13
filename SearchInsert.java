public class SearchInsert {
    public static int searchInsert(int[] nums, int target) {
        sort(nums);
        int n = nums.length;
        int left = 0;
        int right = n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if(nums[mid] == target){
                return mid;
            }
            if (nums[mid] < target) {
                left = mid+1;
            }
            else {
                right = mid - 1;
            }

        }
        return -1;
    }
    public static int[] sort(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] > nums[j]) {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;

                }

            }
        }
        return nums;
    }
    public static void main(String[] args) {
        int[] nums = {1,12,3,4,5,6,7,8,9,10};

        System.out.println(searchInsert(nums, 12));
    }
}
