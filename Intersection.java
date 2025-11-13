import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Intersection {
    public static int[] intersect(int[] nums1 , int[] nums2){
        Map<Integer , Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        for(int num : nums1){
            map.put(num , map.getOrDefault(num , 0) + 1);
        }

        for(int num : nums2){
            if(map.containsKey(num) && map.get(num) > 0){
                result.add(num);
                 map.put(num , map.get(num) - 1);
            }
        }

        int[] resArray = new int[result.size()];
        for(int i = 0 ; i < result.size() ; i++){
            resArray[i] = result.get(i);
        }
        return resArray;
    }

    public static void main(String[] args) {
        int [] arr1 = {4,9,5};
        int [] arr2 = {9,4,9,8,4};
         int[] result = intersect(arr1 , arr2);
        for(int num : result){
            System.out.print(num + " ");
        }
    }
}
