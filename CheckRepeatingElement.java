public class CheckRepeatingElement {
    static void sort(int[] arr){
        int n = arr.length;
        for(int i = 0 ; i< n-1 ; i++){
             for(int j = i+1 ; j < n ; j++){
                 if(arr[i] > arr[j]){
                     int temp = arr[i];
                     arr[i] = arr[j];
                     arr[j] = temp;
                 }
             }
        }
    }

    static  void checkElement(int[] arr){
        int n = arr.length;
        int count = 0;
        for(int i = 0 ; i < n ; i++){
            int flag = 0;
            while(i< n-1 && arr[i] == arr[i+1]){
                flag++;
                i++;
            }
            if(flag> 0){
                System.out.println(arr[i-1]);
            }

        }
    }
    public static void main(String[] args) {
        int[] arr = { 1, 3, 4, 1, 2, 3, 5, 5 };
        sort(arr);
        checkElement(arr);
    }
}
