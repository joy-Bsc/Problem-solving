import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Intersection2 {
    public static int[] intersect(int[] nums1 , int[] nums2){
        Map<Integer,Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        for(int num : nums1){
            map.put(num , (map.getOrDefault(num , 0)+1));
        }

        for(int num : nums2){
           if (map.containsKey(num) && map.get(num) > 0){
               result.add(num);
               map.put(num , map.get(num)-1);
           }
        }

        return result.stream().mapToInt(i -> i).toArray();

    }

    public static void main(String[] args) {
         int[] nums1 = {1,2,2,1};
         int[] nums2 = {2,2};
         int[] result = intersect(nums1 , nums2);
         for(int num : result){
             System.out.print(num + " ");
         }
    }
}
