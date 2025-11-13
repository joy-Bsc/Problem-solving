package EnosisSubmission;

import java.util.ArrayList;
import java.util.List;

public class Problem1 {
    public static long getTriangleArea(List<Integer> x, List<Integer> y) {
         int x1 = x.get(0), y1 = y.get(0);
         int x2 = x.get(1), y2 = y.get(1);
         int x3 = x.get(2), y3 = y.get(2);

         return (long) (0.5*Math.abs((x1*(y2-y3)) + (x2*(y3-y1)) + (x3*(y1-y2))));

    }
    public static void main(String[] args) {
        List<Integer>x = List.of(0,3,0);
        List<Integer>y = List.of(0,5,2);
        System.out.println(getTriangleArea(x, y));

    }
}
