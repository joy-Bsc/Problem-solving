public class FebonacchiSeries {
    static int fibonachi(int n) {
         if(n<= 1) return n;
         return fibonachi(n-1) + fibonachi(n-2);
     }

     static int sqFibonacci(int n) {
        if(n<=1)
            return n;

         int arr[] = new int[n+1];
         arr[0] = 0;
         arr[1] = 1;

         for (int i = 2; i < n + 1; i++)
             arr[i] = arr[i - 1] + arr[i - 2];

         return arr[n];
     }
    public static void main(String[] args) {
        //System.out.println(fibonachi(9));
        System.out.println(sqFibonacci(2));
    }
}
