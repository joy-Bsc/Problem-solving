import java.util.ArrayList;
import java.util.Arrays;

public class Intersection3 {
    public static int[]  intersect(int[] nums1 , int[] nums2){
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        ArrayList<Integer> res = new ArrayList<>();
        int i =0 , j=0;
        while( i < nums1.length  && j< nums2.length){
            if(nums1[i] == nums2[j]){
                res.add(nums1[i]);
                i++;
                j++;
            }else if(nums1[i] < nums2[j]){
                i++;
            }else{
                j++;
            }
        }
        int[] result = new int[res.size()];
        for(int k =0 ; k< res.size(); k++){
            result[k] = res.get(k);
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums1 = {1,2,2,1};
        int[] nums2 = {2,2};
        int[] result = intersect(nums1 , nums2);
        for(int i : result){
            System.out.print(i + " ");
        }
    }
}
