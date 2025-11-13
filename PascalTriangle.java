public class PascalTriangle {
    static void pascalTriangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= n-i; j++) {
                 System.out.print(" ");
            }
            int val = 1;
            for (int k = 0; k <= i; k++) {
                System.out.print(val+" ");
                val = val * (i - k) / (k + 1);
            }
            System.out.println();

        }


    }
    public static void main(String[] args) {
       pascalTriangle(5);
    }
}
