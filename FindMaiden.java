import java.util.Arrays;
import java.util.stream.IntStream;

public class FindMaiden {
    public static double MaidenSortedArray(int [] nums1 , int[] nums2){
        int [] c = IntStream.concat(IntStream.of(nums1),IntStream.of(nums2)).toArray();
        Arrays.sort(c);
        int n = c.length;
        if(n % 2 == 0){
            return ((c[n/2-1] + c[n/2] ) / 2.0);
        }
        else{
            return (c[n/2]);
        }
    }
    public static void main(String[] args) {
        int [] nums1 = new int[]{1,3};
        int [] nums2 = new int[]{2,4};
        System.out.println(MaidenSortedArray(nums1,nums2));

    }
}
