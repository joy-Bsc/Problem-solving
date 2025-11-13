package EnosisSubmission;

import java.util.*;

public class Problem2 {
    public static int findMaximumTasks(List<Integer> task, int m){
        Map<Integer, Integer> map = new HashMap<>();
        for(int t : task){
            map.put(t, map.getOrDefault(t, 0) + 1);

        }
        List<Integer> freq = new ArrayList<>(map.values());
        int left = 0 , right = task.size() ,result = 0;

        while (left <= right){
            int mid = left + (right - left)/2;
            if(distribute(freq,m,mid)){
                result = mid;
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return result;
    }
    private static boolean distribute(List<Integer> freq, int m, int mid){
        int reqNode = 0;
        for(int f : freq){
            reqNode += Math.min(f, mid);
        }
         return reqNode >= m * mid;
    }
    public static void main(String[] args) {
        List<Integer> task = Arrays.asList(1,2,2,1,3,1,3);
        int m = 2;
        System.out.println(findMaximumTasks(task, m));



    }
}
