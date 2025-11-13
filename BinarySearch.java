public class BinarySearch {
    static int bSearch(int [] arr , int target){
        int left = 0;
        int right = arr.length-1;
        while (left<=right){
            int mid = (left+right)/2;
            if (arr[mid]==target){
                return mid;
            }
            if(arr[mid]>target){
                right = mid-1;
            }
            else{
                left = mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println( bSearch(new int [] {1,2,3,4,5,6,7,8,9} , 9) );
    }
}
