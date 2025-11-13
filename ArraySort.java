public class ArraySort {
    static void sort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                }
            }

        }

    }
    public static void main(String[] args) {
         int[] arr = { 5, 4, 3, 2, 1 };
         sort(arr);
         for (int i = 0; i < arr.length; i++) {
             System.out.print(arr[i] + " ");

         }
    }
}
