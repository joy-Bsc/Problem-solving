import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Intesection {
    public static int [] intersect(int[] a, int[] b) {
        Arrays.sort(a);
        Arrays.sort(b);
        List<Integer> result = new ArrayList<Integer>();
        int i =0 ,j=0;
        while(i<a.length && j<b.length){
            if(a[i]<b[j]){
               i++;
            }
            else if(a[i]>b[j]){
                j++;
            }
            else{
                result.add(a[i]);
                i++;
                j++;
            }
        }
        return result.stream().mapToInt(x->x).toArray();
    }
    public static void main(String[] args) {
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};
          System.out.println(Arrays.toString(intersect(nums1, nums2)));
    }
}
