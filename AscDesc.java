public class AscDesc {
   static void sort(int [] arr){
        int n = arr.length;
        for(int i = 0 ; i < n-1 ; i++){
            for(int j = i+1 ; j<n ; j++){
                if(arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                }
            }
        }
        for (int i = 0 ; i <n /2 ; i++){
            System.out.print(arr[i]+" ");
        }
        for(int j = n-1 ; j >n/2 ; j--){
            System.out.print(arr[j]+" ");
        }

    }
    public static void main(String[] args) {
          int [] arr = {11, 23, 42, 16, 83, 73, 59 };
          sort(arr);

    }
}
