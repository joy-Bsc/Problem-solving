public class ReverseArray {
    static void reverseArray(int[] arr) {
        int n = arr.length;
        for(int i = 0; i < n/2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;

        }


    }
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
         reverseArray(arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }

    }
}
